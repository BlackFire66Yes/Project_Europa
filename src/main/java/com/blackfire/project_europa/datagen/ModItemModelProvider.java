package com.blackfire.project_europa.datagen;

import com.blackfire.project_europa.Project_Europa;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

public class ModItemModelProvider extends ItemModelProvider {
    public ModItemModelProvider(PackOutput output, ExistingFileHelper helper) {
        super(output, Project_Europa.MODID, helper);
    }

    @Override
    protected void registerModels() {
        flatBlockItem("abyss_coral");
        flatBlockItem("abyss_kelp");
        flatBlockItem("lumen_coral");
    }

    // Предмет как плоская картинка с текстурой из папки block
    private void flatBlockItem(String name) {
        withExistingParent(name, mcLoc("item/generated"))
                .texture("layer0", modLoc("block/" + name));
    }
}