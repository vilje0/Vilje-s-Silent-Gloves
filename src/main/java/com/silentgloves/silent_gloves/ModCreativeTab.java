package com.silentgloves.silent_gloves;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModCreativeTab {

    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TAB =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, SilentGlovesMod.MODID);

    public static final Supplier<CreativeModeTab> MOD_TAB =
            CREATIVE_MODE_TAB.register("silent_gloves_type",
    () -> CreativeModeTab.builder()
            .title(Component.translatable("creativetab.silentglovesmod.silent_gloves_tab"))
            .icon(() -> new ItemStack(ModItems.MOD_TAB_ICON.get()))
            .displayItems((parameters, output) -> {
                output.accept(ModItems.SILENT_GLOVES.get());
                output.accept(ModItems.MOOK_WORKSHOP.get());
                output.accept(ModItems.MOOK_WORKSHOP_SHEATH.get());
                output.accept(ModItems.CRYSTAL_ATELIER.get());
            }).build());

    public static void register(IEventBus bus) {
        CREATIVE_MODE_TAB.register(bus);
    }
}
