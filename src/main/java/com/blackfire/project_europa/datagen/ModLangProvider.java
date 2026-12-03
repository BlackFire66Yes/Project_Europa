package com.blackfire.project_europa.datagen;

import com.blackfire.project_europa.Project_Europa;
import com.blackfire.project_europa.registry.ModBlocks;
import net.minecraft.data.PackOutput;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.data.LanguageProvider;
import net.neoforged.neoforge.registries.DeferredBlock;

public class ModLangProvider extends LanguageProvider {
    public ModLangProvider(PackOutput output) {
        super(output, Project_Europa.MODID, "en_us");
    }

    @Override
    protected void addTranslations() {
        add("itemGroup.project_europa", "Project Europa");

        addBlock(ModBlocks.ABYSS_STONE, "Abyss Stone");
        addBlock(ModBlocks.ABYSS_CORAL, "Abyss Coral");
        addBlock(ModBlocks.LUMEN_CORAL, "Lumen Coral");
        addBlock(ModBlocks.ABYSS_KELP, "Abyss Kelp");
        addBlock(ModBlocks.ABYSS_KELP_PLANT, "Abyss Kelp Plant");
        addBlock(ModBlocks.ICE_FLOE, "Ice Floe");

        for (DeferredBlock<Block> levelBlock : ModBlocks.LEVEL_BLOCKS) {
            addBlock(levelBlock, titleCase(levelBlock.getId().getPath()));
        }
    }

    // ice_surface -> Ice Surface
    private static String titleCase(String id) {
        StringBuilder sb = new StringBuilder();
        for (String word : id.split("_")) {
            if (!sb.isEmpty()) {
                sb.append(' ');
            }
            sb.append(Character.toUpperCase(word.charAt(0))).append(word.substring(1));
        }
        return sb.toString();
    }
}