package com.rotpaddon.heyya.client.render;

import com.github.standobyte.jojo.client.render.entity.model.stand.StandEntityModel;
import com.github.standobyte.jojo.client.render.entity.model.stand.StandModelRegistry;
import com.github.standobyte.jojo.client.render.entity.renderer.stand.StandEntityRenderer;
import com.mojang.blaze3d.matrix.MatrixStack;
import com.rotpaddon.heyya.AddonMain;
import com.rotpaddon.heyya.entity.HeyYaEntity;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.IRenderTypeBuffer;
import net.minecraft.client.renderer.entity.EntityRendererManager;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.vector.Vector3d;

public class HeyYaRenderer extends StandEntityRenderer<HeyYaEntity, StandEntityModel<HeyYaEntity>> {

    private static final ResourceLocation FLOWEY_TEXTURE_2 =
            new ResourceLocation(AddonMain.MOD_ID, "textures/entity/stand/flowey_emotion_2.png");
    private static final ResourceLocation FLOWEY_TEXTURE_3 =
            new ResourceLocation(AddonMain.MOD_ID, "textures/entity/stand/flowey_emotion_3.png");
    private static final ResourceLocation FLOWEY_TEXTURE_4 =
            new ResourceLocation(AddonMain.MOD_ID, "textures/entity/stand/flowey_emotion_4.png");
    private static final ResourceLocation FLOWEY_TEXTURE_5 =
            new ResourceLocation(AddonMain.MOD_ID, "textures/entity/stand/flowey_emotion_5.png");

    private static final ResourceLocation VERITY_IDLE_TEXTURE =
            new ResourceLocation(AddonMain.MOD_ID, "textures/entity/stand/verity.png");
    private static final ResourceLocation VERITY_TALK_TEXTURE =
            new ResourceLocation(AddonMain.MOD_ID, "textures/entity/stand/verity_talk.png");

    private static final ResourceLocation CAPRI_TEXTURE =
            new ResourceLocation(AddonMain.MOD_ID, "textures/entity/stand/capri.png");
    private static final ResourceLocation CAPRI_TALK_TEXTURE =
            new ResourceLocation(AddonMain.MOD_ID, "textures/entity/stand/capri_talk.png");
    private static final ResourceLocation CAPRI_DANCE_TEXTURE =
            new ResourceLocation(AddonMain.MOD_ID, "textures/entity/stand/capri_dance.png");
    private static final ResourceLocation CAPRI_RARE_TEXTURE =
            new ResourceLocation(AddonMain.MOD_ID, "textures/entity/stand/capri_rare.png");
    private static final ResourceLocation CAPRI_TEXTURE_4 =
            new ResourceLocation(AddonMain.MOD_ID, "textures/entity/stand/capri_4.png");
    private static final ResourceLocation CAPRI_TEXTURE_5 =
            new ResourceLocation(AddonMain.MOD_ID, "textures/entity/stand/capri_5.png");
    private static final ResourceLocation CAPRI_TEXTURE_6 =
            new ResourceLocation(AddonMain.MOD_ID, "textures/entity/stand/capri_6.png");

    @Override
    public ResourceLocation getTextureLocation(HeyYaEntity entity) {
        if (entity.getSkin() == HeyYaEntity.SKIN_FLOWEY) {
            switch (entity.getFloweyEmotionIndex(Minecraft.getInstance().getFrameTime())) {
                case 2: return FLOWEY_TEXTURE_2;
                case 3: return FLOWEY_TEXTURE_3;
                case 4: return FLOWEY_TEXTURE_4;
                case 5: return FLOWEY_TEXTURE_5;
                default: break;
            }
        }
        if (entity.getSkin() == HeyYaEntity.SKIN_VERITY) {
            float partialTick = Minecraft.getInstance().getFrameTime();
            // Verity uses texture 2 only while a chat line is actively being spoken.
            // As soon as the talk timer ends, she returns to texture 1.
            return entity.getTalkIntensity(partialTick) > 0.0F
                    ? VERITY_TALK_TEXTURE
                    : VERITY_IDLE_TEXTURE;
        }
        if (entity.getSkin() == HeyYaEntity.SKIN_CAPRI) {
            float partialTick = Minecraft.getInstance().getFrameTime();
            // During dance Capri stays still and uses only the dedicated dance texture.
            if (entity.isDancing()) {
                return CAPRI_DANCE_TEXTURE;
            }
            // Talking has priority over scheduled expressions: Capri returns to her normal
            // talking textures (1/2) and the usual talk animation even during an emotion.
            if (entity.getTalkIntensity(partialTick) > 0.0F) {
                int frame = ((int) Math.floor(entity.getTalkAnimationTime(partialTick) / 0.7F)) & 1;
                return frame == 0 ? CAPRI_TALK_TEXTURE : CAPRI_TEXTURE;
            }
            int emotion = entity.getCapriEmotionIndex(partialTick);
            if (emotion == 3) return CAPRI_RARE_TEXTURE;
            if (emotion == 4) return CAPRI_TEXTURE_4;
            if (emotion == 5) return CAPRI_TEXTURE_5;
            if (emotion == 6) return CAPRI_TEXTURE_6;
            // Texture 3 can also appear with a 10% chance after a speech line.
            if (entity.isCapriEndFace(partialTick)) {
                return CAPRI_RARE_TEXTURE;
            }
            return CAPRI_TEXTURE;
        }
        return super.getTextureLocation(entity);
    }

    public HeyYaRenderer(EntityRendererManager renderManager) {
        super(renderManager,
                StandModelRegistry.registerModel(new ResourceLocation(AddonMain.MOD_ID, "hey_ya"), HeyYaModel::new),
                new ResourceLocation(AddonMain.MOD_ID, "textures/entity/stand/hey_ya.png"), 0);
    }

    @Override
    public void render(HeyYaEntity entity, float yRotation, float partialTick, MatrixStack matrixStack,
            IRenderTypeBuffer buffer, int packedLight) {
        matrixStack.pushPose();

        // Приклеиваем стенд к игроку на КАЖДОМ кадре: позиция берётся из плавной позиции владельца,
        // а не из позиции самой сущности, которая может отставать на тик.
        // Когда стенд стоит на блоке (способность "Танец"), он рисуется там, где находится сам, лицом к владельцу.
        LivingEntity user = entity.getUser();
        if (user != null && !entity.isDancing() && !entity.isUserSleeping()) {
            Vector3d target = HeyYaEntity.getHangPosition(user, partialTick, entity.getSkin(), entity.tickCount + partialTick);
            double dx = target.x - MathHelper.lerp((double) partialTick, entity.xo, entity.getX());
            double dy = target.y - MathHelper.lerp((double) partialTick, entity.yo, entity.getY());
            double dz = target.z - MathHelper.lerp((double) partialTick, entity.zo, entity.getZ());
            matrixStack.translate(dx, dy, dz);
            yRotation = MathHelper.rotLerp(partialTick, user.yBodyRotO, user.yBodyRot);
            // Capri стоит перед левым плечом и слегка развёрнута к владельцу.
            if (entity.getSkin() == HeyYaEntity.SKIN_CAPRI) {
                yRotation += 45.0F;
            }
        }

        float scale = entity.getSkin() == HeyYaEntity.SKIN_CHARA ? HeyYaEntity.CHARA_MODEL_SCALE : HeyYaEntity.MODEL_SCALE;
        matrixStack.scale(scale, scale, scale);
        // Текстуру и модель выбранного скина подставляет сам RotP (меню JoJo -> Stand Skins)
        super.render(entity, yRotation, partialTick, matrixStack, buffer, packedLight);
        matrixStack.popPose();
    }
}
