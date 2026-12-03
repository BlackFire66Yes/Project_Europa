package com.blackfire.project_europa.registry;

import com.blackfire.project_europa.Project_Europa;
import com.blackfire.project_europa.block.AbyssCoralBlock;
import com.blackfire.project_europa.block.AbyssKelpBlock;
import com.blackfire.project_europa.block.AbyssKelpPlantBlock;
import com.blackfire.project_europa.block.IceFloeBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.List;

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
    public static final DeferredBlock<IceFloeBlock> ICE_FLOE = BLOCKS.registerBlock("ice_floe",
            IceFloeBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS).mapColor(MapColor.ICE));
    private static DeferredBlock<Block> rock(String name) {
        return BLOCKS.registerSimpleBlock(name, BlockBehaviour.Properties.ofFullCopy(Blocks.STONE));

    }

    public static final DeferredBlock<Block> ICE_SURFACE = rock("ice_surface");
    public static final DeferredBlock<Block> ICE_CORE = rock("ice_core");
    public static final DeferredBlock<Block> RIDGE_SURFACE = rock("ridge_surface");
    public static final DeferredBlock<Block> RIDGE_CORE = rock("ridge_core");
    public static final DeferredBlock<Block> PLATEAU_SURFACE = rock("plateau_surface");
    public static final DeferredBlock<Block> PLATEAU_CORE = rock("plateau_core");
    public static final DeferredBlock<Block> SEA_SURFACE = rock("sea_surface");
    public static final DeferredBlock<Block> SEA_CORE = rock("sea_core");
    public static final DeferredBlock<Block> WASTES_SURFACE = rock("wastes_surface");
    public static final DeferredBlock<Block> WASTES_CORE = rock("wastes_core");


    public static final List<DeferredBlock<Block>> LEVEL_BLOCKS = List.of(
            ICE_SURFACE, ICE_CORE, RIDGE_SURFACE, RIDGE_CORE, PLATEAU_SURFACE,
            PLATEAU_CORE, SEA_SURFACE, SEA_CORE, WASTES_SURFACE, WASTES_CORE);
}