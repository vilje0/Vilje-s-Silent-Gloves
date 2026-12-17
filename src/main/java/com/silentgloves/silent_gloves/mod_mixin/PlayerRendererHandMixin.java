package com.silentgloves.silent_gloves.mod_mixin;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.silentgloves.silent_gloves.SilentGlovesMod;
import Weapons.Silent_Gloves.GlovesUtils;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.player.PlayerRenderer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.resources.PlayerSkin;
import net.minecraft.resources.ResourceLocation;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import static net.minecraft.world.entity.player.PlayerModelPart.JACKET;

@Mixin(PlayerRenderer.class)
public class PlayerRendererHandMixin {

    private static final ResourceLocation TEXTURE = new ResourceLocation(SilentGlovesMod.MODID, "textures/skin/gloves.png");

    private static PlayerModel<AbstractClientPlayer> steveModel;
    private static PlayerModel<AbstractClientPlayer> alexModel;

    private PlayerModel<AbstractClientPlayer> getModel(boolean isSlim) {
        if (isSlim) {
            if (alexModel == null) {
                alexModel = new PlayerModel<>(
                        Minecraft.getInstance().getEntityModels().bakeLayer(ModelLayers.PLAYER_SLIM),
                        true
                );
        }
            return alexModel;
    } else {
            if (steveModel == null) {
            steveModel = new PlayerModel<>(
                    Minecraft.getInstance().getEntityModels().bakeLayer(ModelLayers.PLAYER),
                    false
            );
            }
            return steveModel;
        }
    }

    @Inject(method = "renderRightHand", at = @At("TAIL"))
    private void sg$right(PoseStack poseStack, MultiBufferSource multiBufferSource, int light, AbstractClientPlayer clientPlayer, CallbackInfo ci) {
        this.sg$render(poseStack, multiBufferSource, light, false, clientPlayer);
    }
    @Inject(method = "renderLeftHand", at = @At("TAIL"))
    private void sg$left(PoseStack poseStack, MultiBufferSource multiBufferSource, int light, AbstractClientPlayer clientPlayer, CallbackInfo ci) {
        this.sg$render(poseStack, multiBufferSource, light, true, clientPlayer);
    }

    private void sg$render(PoseStack poseStack, MultiBufferSource multiBufferSource, int light, boolean isLeft, AbstractClientPlayer clientPlayer) {
        if (!GlovesUtils.hasGloves(clientPlayer)) {
            return;
        }
        boolean isSlim = clientPlayer.getSkin().model() == PlayerSkin.Model.SLIM;

        PlayerModel<AbstractClientPlayer> playerModel = getModel(isSlim);
        playerModel.setupAnim(clientPlayer, 0, 0, 0, 0,0);

        poseStack.pushPose();
        poseStack.scale(1.001f, 1.001f, 1.001f);
        VertexConsumer vertexConsumer  = multiBufferSource.getBuffer(RenderType.entityCutoutNoCull(TEXTURE));

        if (isLeft) {
            playerModel.leftArm.render(poseStack, vertexConsumer, light, OverlayTexture.NO_OVERLAY, 1f, 1f, 1f, 1f);
            if (clientPlayer.isModelPartShown(JACKET)) {
                playerModel.leftSleeve.render(poseStack, vertexConsumer, light, OverlayTexture.NO_OVERLAY, 1f, 1f, 1f, 1f);
            }
        } else {
            playerModel.rightArm.render(poseStack, vertexConsumer, light, OverlayTexture.NO_OVERLAY, 1f, 1f, 1f, 1f);
            if (clientPlayer.isModelPartShown(JACKET)) {
                playerModel.rightSleeve.render(poseStack, vertexConsumer, light, OverlayTexture.NO_OVERLAY, 1f, 1f, 1f, 1f);
            }
        }
        poseStack.popPose();
    }
}
