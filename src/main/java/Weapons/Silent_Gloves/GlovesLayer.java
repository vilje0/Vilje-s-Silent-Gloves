package Weapons.Silent_Gloves;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.silentgloves.silent_gloves.SilentGlovesMod;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;

import static net.minecraft.world.entity.player.PlayerModelPart.JACKET;

public class GlovesLayer extends RenderLayer<AbstractClientPlayer, PlayerModel<AbstractClientPlayer>> {
    private static final ResourceLocation TEXTURE = new ResourceLocation(SilentGlovesMod.MODID, "textures/skin/gloves.png");

    public GlovesLayer(RenderLayerParent<AbstractClientPlayer, PlayerModel<AbstractClientPlayer>> rendererIn) {
        super(rendererIn);
    }

    @Override
    public void render(PoseStack poseStack, MultiBufferSource bufferSource, int light, AbstractClientPlayer player, float a, float b, float c, float d, float e, float f) {
        if (!GlovesUtils.hasGloves(player)) return;
        PlayerModel<AbstractClientPlayer> model = this.getParentModel();
        model.setupAnim(player, a, b, d, e, f);
        VertexConsumer vertexConsumer = bufferSource.getBuffer(RenderType.entityCutoutNoCull(TEXTURE));

        model.rightArm.render(poseStack, vertexConsumer, light, OverlayTexture.NO_OVERLAY, 1.0F, 1.0f, 1.0f, 1.0f);
        model.leftArm.render(poseStack, vertexConsumer, light, OverlayTexture.NO_OVERLAY, 1f, 1f, 1f, 1f);
        if (player.isModelPartShown(JACKET)) {
            model.rightSleeve.render(poseStack, vertexConsumer, light, OverlayTexture.NO_OVERLAY, 1.0F, 1.0f, 1.0f, 1.0f);
            model.leftSleeve.render(poseStack, vertexConsumer, light, OverlayTexture.NO_OVERLAY, 1.0F, 1.0f, 1.0f, 1.0f);
        }
    }
}
