package Weapons.Crystal_Ateiler;

import com.silentgloves.silent_gloves.SilentGlovesMod;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;

public class CrystalAtelierModel extends GeoModel<CrystalAtelierItem> {
    @Override
    public ResourceLocation getModelResource(CrystalAtelierItem object) {
        return new ResourceLocation(SilentGlovesMod.MODID, "geo/crystal_atelier.geo.json");
    }
    @Override
    public ResourceLocation getTextureResource(CrystalAtelierItem object) {
        return new ResourceLocation(SilentGlovesMod.MODID, "textures/item/crystal_atelier.png");
    }
    @Override
    public ResourceLocation getAnimationResource(CrystalAtelierItem object) {
        return null;
    }
}
