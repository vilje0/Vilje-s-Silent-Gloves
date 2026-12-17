package com.silentgloves.silent_gloves;

import com.mojang.logging.LogUtils;
import com.silentgloves.silent_gloves.ModCreativeTab;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import org.slf4j.Logger;

@Mod(SilentGlovesMod.MODID)
public class SilentGlovesMod {
    public static final String MODID = "silentglovesmod";
    public static final Logger LOGGER = LogUtils.getLogger();

    public SilentGlovesMod(IEventBus modEventBus) {
        ModItems.ITEMS.register(modEventBus);
        ModCreativeTab.register(modEventBus);
    }
}