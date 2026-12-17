package com.silentgloves.silent_gloves;

import Weapons.Crystal_Ateiler.CrystalAtelierItem;
import Weapons.Mook_Workshop.MookWorkshopItem;
import Weapons.Mook_Workshop.MookWorkshopSheathItem;
import Weapons.Silent_Gloves.SilentGlovesItem;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {

    public static final DeferredRegister.Items ITEMS =
            DeferredRegister.createItems("silentglovesmod");

    public static final DeferredItem<SilentGlovesItem> SILENT_GLOVES =
            ITEMS.register("silent_gloves",
                    () -> new SilentGlovesItem(
                            new Item.Properties().stacksTo(1)));
    public static final DeferredItem<Item> MOOK_WORKSHOP_SHEATH =
            ITEMS.register("mook_workshop_sheath",
                    () -> new MookWorkshopSheathItem(new Item.Properties().stacksTo(1)));
    public static final DeferredItem<Item> MOOK_WORKSHOP =
            ITEMS.register("mook_workshop",
                    () ->   new MookWorkshopItem(new Item.Properties().stacksTo(1)));
    public static final DeferredItem<Item> CRYSTAL_ATELIER =
            ITEMS.register("crystal_atelier",
                    () -> new CrystalAtelierItem(new Item.Properties().stacksTo(1)));
    public static final DeferredItem<Item> MOD_TAB_ICON =
            ITEMS.register("mod_tab_icon",
                    () -> new Item(new Item.Properties()));
}
