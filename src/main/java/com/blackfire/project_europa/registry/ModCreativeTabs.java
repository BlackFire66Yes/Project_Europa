package com.blackfire.project_europa.registry;

import com.blackfire.project_europa.Project_Europa;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModCreativeTabs {
    public static final DeferredRegister<CreativeModeTab> TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, Project_Europa.MODID);

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> MAIN =
            TABS.register("main", () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.project_europa"))
                    .icon(() -> ModItems.ABYSS_STONE.get().getDefaultInstance())
                    .displayItems((params, output) -> {
                        output.accept(ModItems.ABYSS_STONE.get());
                        output.accept(ModItems.ABYSS_CORAL.get());
                        output.accept(ModItems.ABYSS_KELP.get());
                        output.accept(ModItems.LUMEN_CORAL.get());
                    })
                    .build());
}