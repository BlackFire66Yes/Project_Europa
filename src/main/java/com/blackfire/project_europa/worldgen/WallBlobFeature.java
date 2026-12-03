package com.blackfire.project_europa.worldgen;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;

// Неровный нарост на ближайшей стене, полу или потолке: несколько пересекающихся долей с рваным краем
public class WallBlobFeature extends Feature<WallBlobConfig> {
    public WallBlobFeature() {
        super(WallBlobConfig.CODEC);
    }

    @Override
    public boolean place(FeaturePlaceContext<WallBlobConfig> context) {
        WorldGenLevel level = context.level();
        RandomSource random = context.random();
        WallBlobConfig config = context.config();
        BlockPos origin = context.origin();
        if (!level.getBlockState(origin).is(Blocks.WATER)) {
            return false;
        }

        // идём в случайном направлении до твёрдого блока
        Direction dir = Direction.getRandom(random);
        BlockPos.MutableBlockPos pos = origin.mutable();
        boolean hit = false;
        for (int i = 0; i < config.maxDistance(); i++) {
            pos.move(dir);
            if (!inRegion(origin, pos)) {
                return false;
            }
            BlockState state = level.getBlockState(pos);
            if (state.getFluidState().is(FluidTags.WATER)) {
                continue;
            }
            hit = state.isFaceSturdy(level, pos, dir.getOpposite());
            break;
        }
        if (!hit) {
            return false;
        }

        // доли: центр на поверхности, радиусы вдоль стены и высота
        int r = config.radius().sample(random);
        double h = r * config.flatness();
        int lobeCount = config.lobes().sample(random);
        double[][] lobes = new double[lobeCount][5];
        for (int i = 0; i < lobeCount; i++) {
            lobes[i][0] = (random.nextDouble() - 0.5) * r;                 // смещение по u
            lobes[i][1] = (random.nextDouble() - 0.5) * r;                 // смещение по v
            lobes[i][2] = r * (0.55 + 0.4 * random.nextDouble());          // радиус по u
            lobes[i][3] = r * (0.55 + 0.4 * random.nextDouble());          // радиус по v
            lobes[i][4] = h * (0.6 + 0.4 * random.nextDouble());           // высота
        }
        int extentT = (int) Math.ceil(1.6 * r);
        int extentN = (int) Math.ceil(h * 1.1) + 1;

        // оси: n от стены в воду, u и v вдоль стены
        int nx = -dir.getStepX();
        int ny = -dir.getStepY();
        int nz = -dir.getStepZ();
        int ux;
        int uy;
        int uz;
        int vx;
        int vy;
        int vz;
        switch (dir.getAxis()) {
            case X -> { ux = 0; uy = 1; uz = 0; vx = 0; vy = 0; vz = 1; }
            case Y -> { ux = 1; uy = 0; uz = 0; vx = 0; vy = 0; vz = 1; }
            default -> { ux = 1; uy = 0; uz = 0; vx = 0; vy = 1; vz = 0; }
        }
        BlockPos base = pos.relative(dir.getOpposite()); // клетка воды вплотную к стене

        // если нарост не помещается в разрешённую область, не рисуем его вовсе (иначе будет срез)
        for (int cu = -1; cu <= 1; cu += 2) {
            for (int cv = -1; cv <= 1; cv += 2) {
                for (int cw = 0; cw <= 1; cw++) {
                    int x = base.getX() + cu * extentT * ux + cv * extentT * vx + cw * extentN * nx;
                    int y = base.getY() + cu * extentT * uy + cv * extentT * vy + cw * extentN * ny;
                    int z = base.getZ() + cu * extentT * uz + cv * extentT * vz + cw * extentN * nz;
                    if (!inRegion(origin, new BlockPos(x, 0, z)) || level.isOutsideBuildHeight(y)) {
                        return false;
                    }
                }
            }
        }

        boolean placed = false;
        BlockPos.MutableBlockPos p = new BlockPos.MutableBlockPos();
        for (int u = -extentT; u <= extentT; u++) {
            for (int v = -extentT; v <= extentT; v++) {
                for (int w = 0; w <= extentN; w++) {
                    boolean inside = false;
                    for (double[] lobe : lobes) {
                        double a = (u + 0.5 - lobe[0]) / lobe[2];
                        double b = (v + 0.5 - lobe[1]) / lobe[3];
                        double c = (w + 0.5) / lobe[4];
                        double jitter = (random.nextDouble() - 0.5) * config.jaggedness() * 2;
                        if (a * a + b * b + c * c <= 1.0 + jitter) {
                            inside = true;
                            break;
                        }
                    }
                    if (!inside) {
                        continue;
                    }
                    p.set(base.getX() + u * ux + v * vx + w * nx,
                            base.getY() + u * uy + v * vy + w * ny,
                            base.getZ() + u * uz + v * vz + w * nz);
                    if (level.getBlockState(p).is(Blocks.WATER)) {
                        level.setBlock(p, config.state().getState(random, p), 2);
                        placed = true;
                    }
                }
            }
        }
        return placed;
    }

    // Писать можно только в пределах одного чанка вокруг того, который сейчас генерируется
    static boolean inRegion(BlockPos origin, BlockPos p) {
        return Math.abs((p.getX() >> 4) - (origin.getX() >> 4)) <= 1
                && Math.abs((p.getZ() >> 4) - (origin.getZ() >> 4)) <= 1;
    }
}