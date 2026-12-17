package Weapons.Silent_Gloves;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import top.theillusivec4.curios.api.CuriosApi;

public class GlovesUtils {
    public static boolean hasGloves(LivingEntity texture) {
        return CuriosApi.getCuriosInventory(texture)
                .map(inventory -> inventory.getCurios().get("gloves"))
                .map(handler -> {
                    for (int i = 0; i < handler.getSlots(); i++) {
                        ItemStack stack = handler.getStacks().getStackInSlot(i);
                        if (!stack.isEmpty()) return true;
                    }
                    return false;
                }).orElse(false);
    }
}
