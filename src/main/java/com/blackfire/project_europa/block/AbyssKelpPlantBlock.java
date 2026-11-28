package com.blackfire.project_europa.block;

import com.blackfire.project_europa.registry.ModBlocks;
import com.mojang.serialization.MapCodec;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.GrowingPlantBodyBlock;
import net.minecraft.world.level.block.GrowingPlantHeadBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.shapes.Shapes;

public class AbyssKelpPlantBlock extends GrowingPlantBodyBlock {
    public static final MapCodec<AbyssKelpPlantBlock> CODEC = simpleCodec(AbyssKelpPlantBlock::new);

    public AbyssKelpPlantBlock(Properties properties) {
        super(properties, Direction.UP, Shapes.block(), true);
    }

    @Override
    protected MapCodec<AbyssKelpPlantBlock> codec() {
        return CODEC;
    }

    @Override
    protected GrowingPlantHeadBlock getHeadBlock() {
        return ModBlocks.ABYSS_KELP.get();
    }

    @Override
    protected FluidState getFluidState(BlockState state) {
        return Fluids.WATER.getSource(false);
    }
}