package com.blackfire.project_europa.registry;

import com.blackfire.project_europa.Project_Europa;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredBlock;

public class ModItems {
    public static final DeferredRegister.Items ITEMS =
            DeferredRegister.createItems(Project_Europa.MODID);
    static {
        for (DeferredBlock<Block> block : ModBlocks.LEVEL_BLOCKS) {
            ITEMS.registerSimpleBlockItem(block.getId().getPath(), block);
        }
    }
    public static final DeferredItem<BlockItem> ABYSS_STONE =
            ITEMS.registerSimpleBlockItem("abyss_stone", ModBlocks.ABYSS_STONE);
    public static final DeferredItem<BlockItem> ABYSS_CORAL =
            ITEMS.registerSimpleBlockItem("abyss_coral", ModBlocks.ABYSS_CORAL);
    public static final DeferredItem<BlockItem> ABYSS_KELP =
            ITEMS.registerSimpleBlockItem("abyss_kelp", ModBlocks.ABYSS_KELP);
    public static final DeferredItem<BlockItem> LUMEN_CORAL =
            ITEMS.registerSimpleBlockItem("lumen_coral", ModBlocks.LUMEN_CORAL);
    public static final DeferredItem<BlockItem> ICE_FLOE =
            ITEMS.registerSimpleBlockItem("ice_floe", ModBlocks.ICE_FLOE);
}
