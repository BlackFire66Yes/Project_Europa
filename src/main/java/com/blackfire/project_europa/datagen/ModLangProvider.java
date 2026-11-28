package com.blackfire.project_europa.datagen;

import com.blackfire.project_europa.Project_Europa;
import com.blackfire.project_europa.registry.ModBlocks;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.LanguageProvider;

public class ModLangProvider extends LanguageProvider {
    public ModLangProvider(PackOutput output) {
        super(output, Project_Europa.MODID, "en_us");
    }

    @Override
    protected void addTranslations() {
        addBlock(ModBlocks.ABYSS_STONE, "Abyss Stone");
        add("itemGroup.project_europa", "Project Europa");
        addBlock(ModBlocks.ABYSS_CORAL, "Abyss Coral");
        addBlock(ModBlocks.ABYSS_KELP, "Abyss Kelp");
        addBlock(ModBlocks.ABYSS_KELP_PLANT, "Abyss Kelp Plant");
        addBlock(ModBlocks.LUMEN_CORAL, "Lumen Coral");
    }
}