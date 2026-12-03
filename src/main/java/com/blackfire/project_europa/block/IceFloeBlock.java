package com.blackfire.project_europa.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.world.level.block.HalfTransparentBlock;

public class IceFloeBlock extends HalfTransparentBlock {
    public static final MapCodec<IceFloeBlock> CODEC = simpleCodec(IceFloeBlock::new);

    public IceFloeBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected MapCodec<IceFloeBlock> codec() {
        return CODEC;
    }
}