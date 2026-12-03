package com.blackfire.project_europa.worldgen;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.valueproviders.IntProvider;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;

public record WallBlobConfig(BlockStateProvider state, IntProvider radius, double flatness,
                             IntProvider lobes, double jaggedness, int maxDistance)
        implements FeatureConfiguration {
    public static final Codec<WallBlobConfig> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            BlockStateProvider.CODEC.fieldOf("state").forGetter(WallBlobConfig::state),
            IntProvider.codec(1, 12).fieldOf("radius").forGetter(WallBlobConfig::radius),
            Codec.doubleRange(0.1, 3.0).fieldOf("flatness").forGetter(WallBlobConfig::flatness),
            IntProvider.codec(1, 6).fieldOf("lobes").forGetter(WallBlobConfig::lobes),
            Codec.doubleRange(0.0, 0.9).fieldOf("jaggedness").forGetter(WallBlobConfig::jaggedness),
            Codec.intRange(1, 16).fieldOf("max_distance").forGetter(WallBlobConfig::maxDistance)
    ).apply(instance, WallBlobConfig::new));
}