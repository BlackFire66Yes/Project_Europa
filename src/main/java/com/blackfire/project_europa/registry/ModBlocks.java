package com.blackfire.project_europa.registry;

import com.blackfire.project_europa.Project_Europa;
import com.blackfire.project_europa.block.AbyssCoralBlock;
import com.blackfire.project_europa.block.AbyssKelpBlock;
import com.blackfire.project_europa.block.AbyssKelpPlantBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS =
            DeferredRegister.createBlocks(Project_Europa.MODID);

    public static final DeferredBlock<Block> ABYSS_STONE = BLOCKS.registerSimpleBlock(
            "abyss_stone", BlockBehaviour.Properties.ofFullCopy(Blocks.STONE));
    public static final DeferredBlock<AbyssCoralBlock> ABYSS_CORAL = BLOCKS.registerBlock("abyss_coral",
            AbyssCoralBlock::new,
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_PURPLE)
                    .noCollission()
                    .noOcclusion()
                    .instabreak()
                    .sound(SoundType.WET_GRASS)
                    .pushReaction(PushReaction.DESTROY));
    public static final DeferredBlock<AbyssKelpBlock> ABYSS_KELP = BLOCKS.registerBlock("abyss_kelp",
            AbyssKelpBlock::new,
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.WATER)
                    .noCollission()
                    .randomTicks()
                    .instabreak()
                    .sound(SoundType.WET_GRASS)
                    .pushReaction(PushReaction.DESTROY));

    public static final DeferredBlock<AbyssKelpPlantBlock> ABYSS_KELP_PLANT = BLOCKS.registerBlock("abyss_kelp_plant",
            AbyssKelpPlantBlock::new,
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.WATER)
                    .noCollission()
                    .instabreak()
                    .sound(SoundType.WET_GRASS)
                    .pushReaction(PushReaction.DESTROY));
    public static final DeferredBlock<AbyssCoralBlock> LUMEN_CORAL = BLOCKS.registerBlock("lumen_coral",
            AbyssCoralBlock::new,
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_CYAN)
                    .noCollission()
                    .noOcclusion()
                    .instabreak()
                    .lightLevel(state -> 11)
                    .sound(SoundType.WET_GRASS)
                    .pushReaction(PushReaction.DESTROY));
}