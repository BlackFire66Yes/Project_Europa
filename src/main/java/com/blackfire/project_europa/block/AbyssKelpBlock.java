package com.blackfire.project_europa.block;

import com.blackfire.project_europa.registry.ModBlocks;
import com.mojang.serialization.MapCodec;
import net.minecraft.core.Direction;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.GrowingPlantHeadBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.shapes.VoxelShape;

public class AbyssKelpBlock extends GrowingPlantHeadBlock {
    public static final MapCodec<AbyssKelpBlock> CODEC = simpleCodec(AbyssKelpBlock::new);
    protected static final VoxelShape SHAPE = Block.box(0.0, 0.0, 0.0, 16.0, 9.0, 16.0);

    public AbyssKelpBlock(Properties properties) {
        // растёт вверх, планирует тики воды, шанс роста за случайный тик 14%
        super(properties, Direction.UP, SHAPE, true, 0.14);
    }

    @Override
    protected MapCodec<AbyssKelpBlock> codec() {
        return CODEC;
    }

    // Ставить можно только в полный блок воды
    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        FluidState fluid = context.getLevel().getFluidState(context.getClickedPos());
        return fluid.is(FluidTags.WATER) && fluid.getAmount() == 8
                ? super.getStateForPlacement(context) : null;
    }

    // Куда может прорасти верхушка
    @Override
    protected boolean canGrowInto(BlockState state) {
        return state.is(Blocks.WATER);
    }

    // Чем становится прежняя верхушка, когда над ней вырастает новая
    @Override
    protected Block getBodyBlock() {
        return ModBlocks.ABYSS_KELP_PLANT.get();
    }

    @Override
    protected int getBlocksToGrowWhenBonemealed(RandomSource random) {
        return 1;
    }

    @Override
    protected FluidState getFluidState(BlockState state) {
        return Fluids.WATER.getSource(false);
    }
}