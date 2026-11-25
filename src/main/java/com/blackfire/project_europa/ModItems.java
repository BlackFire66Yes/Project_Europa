package com.blackfire.project_europa.registry;

import com.blackfire.project_europa.Project_Europa;
import net.minecraft.world.item.BlockItem;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister.Items ITEMS =
            DeferredRegister.createItems(Project_Europa.MODID);

    public static final DeferredItem<BlockItem> ABYSS_STONE =
            ITEMS.registerSimpleBlockItem("abyss_stone", ModBlocks.ABYSS_STONE);
}
