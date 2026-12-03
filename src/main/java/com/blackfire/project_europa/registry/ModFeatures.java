package com.blackfire.project_europa.registry;

import com.blackfire.project_europa.Project_Europa;
import com.blackfire.project_europa.worldgen.WallBlobFeature;
import com.blackfire.project_europa.worldgen.WallCoatFeature;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModFeatures {
    public static final DeferredRegister<Feature<?>> FEATURES =
            DeferredRegister.create(Registries.FEATURE, Project_Europa.MODID);

    public static final DeferredHolder<Feature<?>, WallCoatFeature> WALL_COAT =
            FEATURES.register("wall_coat", WallCoatFeature::new);
    public static final DeferredHolder<Feature<?>, WallBlobFeature> WALL_BLOB =
            FEATURES.register("wall_blob", WallBlobFeature::new);
}