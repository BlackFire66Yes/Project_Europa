package com.blackfire.project_europa.datagen;

import com.blackfire.project_europa.registry.ModBlocks;
import com.blackfire.project_europa.registry.ModItems;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.registries.DeferredBlock;

import java.util.Set;

public class ModBlockLootProvider extends BlockLootSubProvider {
    public ModBlockLootProvider(HolderLookup.Provider registries) {
        super(Set.of(), FeatureFlags.REGISTRY.allFlags(), registries);
    }

    @Override
    protected void generate() {
        dropSelf(ModBlocks.ABYSS_STONE.get());
        dropSelf(ModBlocks.ABYSS_CORAL.get());
        dropSelf(ModBlocks.LUMEN_CORAL.get());
        dropSelf(ModBlocks.ABYSS_KELP.get());
        dropOther(ModBlocks.ABYSS_KELP_PLANT.get(), ModItems.ABYSS_KELP.get());
        dropSelf(ModBlocks.ICE_FLOE.get());

        for (DeferredBlock<Block> levelBlock : ModBlocks.LEVEL_BLOCKS) {
            dropSelf(levelBlock.get());
        }
    }

    @Override
    protected Iterable<Block> getKnownBlocks() {
        return ModBlocks.BLOCKS.getEntries().stream().map(Holder::value)::iterator;
    }
}