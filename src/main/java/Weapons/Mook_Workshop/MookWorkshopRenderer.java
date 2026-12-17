package Weapons.Mook_Workshop;

import software.bernie.geckolib.renderer.GeoItemRenderer;


public class MookWorkshopRenderer extends GeoItemRenderer<MookWorkshopItem> {
    public MookWorkshopRenderer() {
        super(new MookWorkshopModel());
    }
}
