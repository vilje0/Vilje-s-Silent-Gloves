package com.silentgloves.silent_gloves;

import Weapons.Silent_Gloves.GlovesData;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

import java.util.function.Supplier;

public class ModAttachments {
    public static final DeferredRegister<AttachmentType<?>> ATTACHMENT_TYPES =
            DeferredRegister.create(NeoForgeRegistries.ATTACHMENT_TYPES, SilentGlovesMod.MODID);
    public static final Supplier<AttachmentType<GlovesData>> GLOVES_DATA =
            ATTACHMENT_TYPES.register("gloves_data", () -> AttachmentType.serializable(() -> new GlovesData()).build());
    public static void register(IEventBus eventBus) {
        ATTACHMENT_TYPES.register(eventBus);
    }
}
