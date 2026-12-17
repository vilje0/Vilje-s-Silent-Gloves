package Weapons.Mook_Workshop;

import com.silentgloves.silent_gloves.SilentGlovesMod;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class MookWorkshopModel extends GeoModel<MookWorkshopItem> {
    @Override
    public ResourceLocation getModelResource(MookWorkshopItem object) {
        return new ResourceLocation(SilentGlovesMod.MODID, "geo/mook_workshop.geo.json");
    }
    @Override
    public ResourceLocation getTextureResource(MookWorkshopItem object) {
        return new ResourceLocation(SilentGlovesMod.MODID, "textures/item/mook_workshop.png");
    }
    @Override
    public ResourceLocation getAnimationResource(MookWorkshopItem object) {
        return null;
    }
}
