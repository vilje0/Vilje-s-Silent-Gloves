package Weapons.Silent_Gloves;

import net.minecraft.nbt.CompoundTag;
import net.neoforged.neoforge.common.util.INBTSerializable;

public class GlovesData implements INBTSerializable<CompoundTag> {
    public int selectedWeapon = 0;
    public int furiosoStack = 0;
    public int hitMask = 0;

    @Override
    public CompoundTag serializeNBT() {
        CompoundTag tag = new CompoundTag();
        tag.putInt("selectedWeapon", selectedWeapon);
        tag.putInt("furiosoStack", furiosoStack);
        tag.putInt("hitMask", hitMask);
        return tag;
    }
    @Override
    public void deserializeNBT(CompoundTag tag) {
        this.selectedWeapon = tag.getInt("selectedWeapon");
        this.furiosoStack = tag.getInt("furiosoStack");
        this.hitMask = tag.getInt("hitMask");
    }

    public boolean hasWeaponHit(int weaponIndex) {
        return (hitMask & (1<<weaponIndex)) != 0;
    }

    public void markWeaponHit(int weaponIndex) {
        hitMask |= (1 << weaponIndex);

    }

    public void resetHitMask() {
        this.hitMask = 0;
    }

    public void resetAll() {
        this.furiosoStack = 0;
        this.selectedWeapon = 0;
        this.hitMask = 0;
    }
}
