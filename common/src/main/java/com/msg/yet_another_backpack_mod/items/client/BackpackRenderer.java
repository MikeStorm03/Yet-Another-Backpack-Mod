package com.msg.yet_another_backpack_mod.items.client;

import java.util.List;
import java.util.function.Consumer;

import com.mojang.blaze3d.vertex.PoseStack;

import io.wispforest.accessories.Accessories;
import io.wispforest.accessories.api.client.AccessoryRenderer;
import io.wispforest.accessories.api.client.Side;
import io.wispforest.accessories.api.client.DefaultAccessoryRenderer.RenderHelper;
import io.wispforest.accessories.api.client.rendering.ClientTransformationUtils;
import io.wispforest.accessories.api.client.rendering.ModelTransformUtils;
import io.wispforest.accessories.api.components.AccessoriesDataComponents;
import io.wispforest.accessories.api.components.AccessoryRenderTransformations;
import io.wispforest.accessories.api.slot.SlotReference;
import io.wispforest.accessories.compat.config.RenderSlotTarget;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomModelData;

public class BackpackRenderer implements AccessoryRenderer {

    private static final CustomModelData customModelValue3D = new CustomModelData(31101);
    private final RenderHelper renderHelper = new RenderHelper() {
                                @Override
                                public <M extends LivingEntity> void render(Consumer<PoseStack> renderCall, PoseStack matrices, HumanoidModel<M> humanoidModel, SlotReference reference) {
                                    ModelTransformUtils.transformToFace(matrices, reference.entity(), humanoidModel, "body", Side.BACK);
                                    matrices.scale(1f, 1f, 1f);
                                    renderCall.accept(matrices);
                                }
                            };

    public BackpackRenderer(){
    }

    @Override
    public <M extends LivingEntity> void render(ItemStack stack, SlotReference reference, PoseStack matrices,
            EntityModel<M> model, MultiBufferSource multiBufferSource, int light, float limbSwing,
            float limbSwingAmount, float partialTicks, float ageInTicks, float netHeadYaw, float headPitch) {

        if (!(model instanceof HumanoidModel<? extends LivingEntity> humanoidModel)) return;

        if (reference.slotName().equals("back")) {

            List<RenderSlotTarget> disableRenderList = Accessories.config().clientOptions.disabledDefaultRenders();
            if (!disableRenderList.isEmpty()) {
                RenderSlotTarget slotConfig = Accessories.config().clientOptions.disabledDefaultRenders().get(reference.slot());
                if (reference.slotName().equals(slotConfig.slotType) && slotConfig.targetType.isValid(stack.getItem())) return;
            }

            ItemStack stack2 = stack.copy();
            
            stack2.set(DataComponents.CUSTOM_MODEL_DATA, customModelValue3D);
            Consumer<PoseStack> render = (poseStack) -> Minecraft.getInstance().getItemRenderer().renderStatic(stack2,
                                                                                                            ItemDisplayContext.FIXED,
                                                                                                            light,
                                                                                                            OverlayTexture.WHITE_OVERLAY_V,
                                                                                                            poseStack,
                                                                                                            multiBufferSource,
                                                                                                            reference.entity().level(),
                                                                                                            0);

            var translationData = stack.getOrDefault(AccessoriesDataComponents.RENDER_TRANSFORMATIONS, AccessoryRenderTransformations.EMPTY);

            Consumer<PoseStack> translationAndRender = poseStack -> {
                ClientTransformationUtils.transformStack(translationData.transformations(), poseStack, reference.entity(), humanoidModel, () -> {
                    render.accept(poseStack);
                });
            };

            if(!translationData.disableDefaultTranslations()) renderHelper.render(translationAndRender, matrices, humanoidModel, reference);
            else translationAndRender.accept(matrices);
        }

    }
    
}
