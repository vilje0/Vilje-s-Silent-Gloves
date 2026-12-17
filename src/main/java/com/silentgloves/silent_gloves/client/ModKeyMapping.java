package com.silentgloves.silent_gloves.client;

import com.mojang.blaze3d.platform.InputConstants;
import com.silentgloves.silent_gloves.SilentGlovesMod;
import net.minecraft.client.KeyMapping;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;

@Mod.EventBusSubscriber(modid = SilentGlovesMod.MODID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ModKeyMapping {

    public static final KeyMapping SWITCH_CURRENT_WEAPON = new KeyMapping(
            "key.silentglovesmod.switch_weapon",
            InputConstants.KEY_R,
            "key.categories.silentglovesmod"
    );

    @SubscribeEvent
    public static void onKeyRegister(RegisterKeyMappingsEvent event) {
        event.register(SWITCH_CURRENT_WEAPON);
    }
}
