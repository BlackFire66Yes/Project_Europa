package com.blackfire.project_europa.registry;

import com.blackfire.project_europa.Project_Europa;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS =
            DeferredRegister.createBlocks(Project_Europa.MODID);

    public static final DeferredBlock<Block> ABYSS_STONE = BLOCKS.registerSimpleBlock(
            "abyss_stone", BlockBehaviour.Properties.ofFullCopy(Blocks.STONE));
}