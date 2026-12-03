package com.blackfire.project_europa.datagen;

import com.blackfire.project_europa.Project_Europa;
import com.blackfire.project_europa.registry.ModBlocks;
import net.minecraft.data.PackOutput;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.neoforged.neoforge.client.model.generators.BlockStateProvider;
import net.neoforged.neoforge.client.model.generators.ConfiguredModel;
import net.neoforged.neoforge.client.model.generators.ModelFile;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.registries.DeferredBlock;

public class ModBlockStateProvider extends BlockStateProvider {
    public ModBlockStateProvider(PackOutput output, ExistingFileHelper helper) {
        super(output, Project_Europa.MODID, helper);
    }

    @Override
    protected void registerStatesAndModels() {
        simpleBlockWithItem(ModBlocks.ABYSS_STONE.get(), cubeAll(ModBlocks.ABYSS_STONE.get()));

        // растения со свойством waterlogged
        waterloggedCross(ModBlocks.ABYSS_CORAL, "abyss_coral");
        waterloggedCross(ModBlocks.LUMEN_CORAL, "lumen_coral");

        // водоросль
        ModelFile kelp = crossModel("abyss_kelp");
        getVariantBuilder(ModBlocks.ABYSS_KELP.get())
                .forAllStatesExcept(state -> ConfiguredModel.builder().modelFile(kelp).build(),
                        BlockStateProperties.AGE_25);
        simpleBlock(ModBlocks.ABYSS_KELP_PLANT.get(), crossModel("abyss_kelp_plant"));

        // блоки уровней (у ледяной поверхности три случайные текстуры)
        for (DeferredBlock<Block> levelBlock : ModBlocks.LEVEL_BLOCKS) {
            if (levelBlock != ModBlocks.ICE_SURFACE) {
                simpleBlockWithItem(levelBlock.get(), cubeAll(levelBlock.get()));
            }
        }
        ModelFile ice0 = models().cubeAll("ice_surface", modLoc("block/ice_surface"));
        ModelFile ice1 = models().cubeAll("ice_surface_1", modLoc("block/ice_surface_1"));
        ModelFile ice2 = models().cubeAll("ice_surface_2", modLoc("block/ice_surface_2"));
        simpleBlock(ModBlocks.ICE_SURFACE.get(),
                new ConfiguredModel(ice0), new ConfiguredModel(ice1), new ConfiguredModel(ice2));
        simpleBlockItem(ModBlocks.ICE_SURFACE.get(), ice0);
        ModelFile floe = models().cubeAll("ice_floe", modLoc("block/ice_floe")).renderType("translucent");
        simpleBlockWithItem(ModBlocks.ICE_FLOE.get(), floe);
    }

    // Крестообразная модель с прозрачными пикселями
    private ModelFile crossModel(String name) {
        return models().cross(name, modLoc("block/" + name)).renderType("cutout");
    }

    // Одна и та же модель для обоих значений waterlogged
    private void waterloggedCross(DeferredBlock<? extends Block> block, String name) {
        ModelFile model = crossModel(name);
        getVariantBuilder(block.get())
                .forAllStatesExcept(state -> ConfiguredModel.builder().modelFile(model).build(),
                        BlockStateProperties.WATERLOGGED);
    }
}