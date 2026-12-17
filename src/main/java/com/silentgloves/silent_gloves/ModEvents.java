package com.silentgloves.silent_gloves;

import Weapons.Silent_Gloves.GlovesData;
import net.minecraft.world.entity.player.Player;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.event.entity.living.LivingHurtEvent;

@Mod.EventBusSubscriber(modid = SilentGlovesMod.MODID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class ModEvents {

    @SubscribeEvent
    public static void onLivingHurt(LivingHurtEvent event) {
        if (event.getSource().getEntity() instanceof Player player) {
            if (player.getMainHandItem().is(ModItems.SILENT_GLOVES.get())) {
                GlovesData glovesData = player.getData(ModAttachments.GLOVES_DATA.get());
                int currentWeaponIndex = glovesData.selectedWeapon;
                if (!glovesData.hasWeaponHit(currentWeaponIndex)) {
                    glovesData.furiosoStack++;
                    glovesData.markWeaponHit(currentWeaponIndex);
                    player.displayClientMessage(
                            net.minecraft.network.chat.Component.literal("Furioso Stack" + glovesData.furiosoStack + " (Weapon" + currentWeaponIndex + "hit)"),
                            true
                    );
                }
            }
        }
    }
}
