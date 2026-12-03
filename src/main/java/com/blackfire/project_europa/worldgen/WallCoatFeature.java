package com.blackfire.project_europa.worldgen;

import com.blackfire.project_europa.Project_Europa;
import com.blackfire.project_europa.registry.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.chunk.LevelChunkSection;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.Predicate;

// Заменяет внутренние блоки, которые соприкасаются с водой, на блоки поверхности того же уровня
public class WallCoatFeature extends Feature<NoneFeatureConfiguration> {
    private static final int S = 18; // секция 16 + рамка по 1 блоку
    private static final AtomicLong TOTAL_NANOS = new AtomicLong();
    private static final AtomicInteger CHUNKS = new AtomicInteger();
    private static volatile Map<Block, BlockState> coatMap;

    public WallCoatFeature() {
        super(NoneFeatureConfiguration.CODEC);
    }

    private static Map<Block, BlockState> coatMap() {
        Map<Block, BlockState> map = coatMap;
        if (map == null) {
            map = new HashMap<>();
            map.put(ModBlocks.ICE_CORE.get(), ModBlocks.ICE_SURFACE.get().defaultBlockState());
            map.put(ModBlocks.RIDGE_CORE.get(), ModBlocks.RIDGE_SURFACE.get().defaultBlockState());
            map.put(ModBlocks.PLATEAU_CORE.get(), ModBlocks.PLATEAU_SURFACE.get().defaultBlockState());
            map.put(ModBlocks.SEA_CORE.get(), ModBlocks.SEA_SURFACE.get().defaultBlockState());
            map.put(ModBlocks.WASTES_CORE.get(), ModBlocks.WASTES_SURFACE.get().defaultBlockState());
            coatMap = map;
        }
        return map;
    }

    @Override
    public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
        long start = System.nanoTime();
        WorldGenLevel level = context.level();
        BlockPos origin = context.origin();
        ChunkAccess chunk = level.getChunk(origin);
        LevelChunkSection[] sections = chunk.getSections();
        Map<Block, BlockState> map = coatMap();
        Predicate<BlockState> isCore = state -> map.containsKey(state.getBlock());
        boolean[] water = new boolean[S * S * S];
        BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos();
        int minY = level.getMinBuildHeight();
        int maxY = level.getMaxBuildHeight();
        boolean changed = false;

        for (int i = 0; i < sections.length; i++) {
            LevelChunkSection section = sections[i];
            if (section.hasOnlyAir() || !section.maybeHas(isCore)) {
                continue; // в секции нет внутренних блоков, делать нечего
            }
            int baseY = minY + i * 16;
            fillWaterMask(level, section, water, origin.getX(), baseY, origin.getZ(), minY, maxY, pos);
            for (int y = 0; y < 16; y++) {
                for (int z = 0; z < 16; z++) {
                    for (int x = 0; x < 16; x++) {
                        BlockState coat = map.get(section.getBlockState(x, y, z).getBlock());
                        if (coat != null && touchesWater(water, x + 1, y + 1, z + 1)) {
                            section.setBlockState(x, y, z, coat, false);
                            changed = true;
                        }
                    }
                }
            }
        }
        if (changed) {
            chunk.setUnsaved(true);
        }
        report(System.nanoTime() - start);
        return changed;
    }

    private static void fillWaterMask(WorldGenLevel level, LevelChunkSection section, boolean[] water,
                                      int ox, int baseY, int oz, int minY, int maxY,
                                      BlockPos.MutableBlockPos pos) {
        for (int y = 0; y < 16; y++) {
            for (int z = 0; z < 16; z++) {
                for (int x = 0; x < 16; x++) {
                    water[index(x + 1, y + 1, z + 1)] = section.getFluidState(x, y, z).is(FluidTags.WATER);
                }
            }
        }
        // грани соседних секций и чанков (только шесть сторон, углы не нужны)
        for (int a = 0; a < 16; a++) {
            for (int b = 0; b < 16; b++) {
                water[index(0, a + 1, b + 1)] = isWater(level, pos.set(ox - 1, baseY + a, oz + b), minY, maxY);
                water[index(17, a + 1, b + 1)] = isWater(level, pos.set(ox + 16, baseY + a, oz + b), minY, maxY);
                water[index(a + 1, 0, b + 1)] = isWater(level, pos.set(ox + a, baseY - 1, oz + b), minY, maxY);
                water[index(a + 1, 17, b + 1)] = isWater(level, pos.set(ox + a, baseY + 16, oz + b), minY, maxY);
                water[index(a + 1, b + 1, 0)] = isWater(level, pos.set(ox + a, baseY + b, oz - 1), minY, maxY);
                water[index(a + 1, b + 1, 17)] = isWater(level, pos.set(ox + a, baseY + b, oz + 16), minY, maxY);
            }
        }
    }

    private static boolean isWater(WorldGenLevel level, BlockPos pos, int minY, int maxY) {
        return pos.getY() >= minY && pos.getY() < maxY && level.getFluidState(pos).is(FluidTags.WATER);
    }

    private static int index(int x, int y, int z) {
        return (y * S + z) * S + x;
    }

    private static boolean touchesWater(boolean[] w, int x, int y, int z) {
        return w[index(x - 1, y, z)] || w[index(x + 1, y, z)]
                || w[index(x, y - 1, z)] || w[index(x, y + 1, z)]
                || w[index(x, y, z - 1)] || w[index(x, y, z + 1)];
    }

    private static void report(long nanos) {
        long total = TOTAL_NANOS.addAndGet(nanos);
        int n = CHUNKS.incrementAndGet();
        if (n % 100 == 0) {
            Project_Europa.LOGGER.info("[wall_coat] в среднем {} мс на чанк ({} чанков)",
                    String.format("%.1f", total / 1.0e6 / n), n);
        }
    }
}