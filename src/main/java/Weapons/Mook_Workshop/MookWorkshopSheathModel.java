package Weapons.Mook_Workshop;

import com.silentgloves.silent_gloves.SilentGlovesMod;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class MookWorkshopSheathModel extends GeoModel<MookWorkshopSheathItem> {
    @Override
    public ResourceLocation getModelResource(MookWorkshopSheathItem object) {
        return new ResourceLocation(SilentGlovesMod.MODID, "geo/mook_workshop_sheath.geo.json");
    }
    @Override
    public ResourceLocation getTextureResource(MookWorkshopSheathItem object) {
        return new ResourceLocation(SilentGlovesMod.MODID, "textures/item/mook_workshop_sheath.png");
    }
    @Override
    public ResourceLocation getAnimationResource(MookWorkshopSheathItem object) {
        return null;
    }
}
