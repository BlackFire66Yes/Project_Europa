package com.blackfire.project_europa.datagen;

import com.blackfire.project_europa.Project_Europa;
import com.blackfire.project_europa.registry.ModBlocks;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.registries.DeferredBlock;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagProvider extends BlockTagsProvider {
    public ModBlockTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookup,
                               ExistingFileHelper helper) {
        super(output, lookup, Project_Europa.MODID, helper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(BlockTags.MINEABLE_WITH_PICKAXE).add(ModBlocks.ABYSS_STONE.get());

        for (DeferredBlock<Block> levelBlock : ModBlocks.LEVEL_BLOCKS) {
            tag(BlockTags.MINEABLE_WITH_PICKAXE).add(levelBlock.get());
        }
        tag(BlockTags.MINEABLE_WITH_PICKAXE).add(ModBlocks.ICE_FLOE.get());
    }
}
