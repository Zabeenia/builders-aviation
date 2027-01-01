package zabeenia.buildersaviation.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;

import net.fabricmc.fabric.api.client.rendering.v1.ArmorRenderer;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;

import zabeenia.buildersaviation.BuilderSAviationSurvivalFlight;
import zabeenia.buildersaviation.client.model.CookingPotHelmetModel;

import org.jspecify.annotations.NonNull;

public class CookingPotHelmetRenderer implements ArmorRenderer {

    private static final Identifier TEXTURE =
            BuilderSAviationSurvivalFlight.id(
                    "textures/item/cooking_pot_helmet.png"
            );

    private final ModelPart helmet;

    public CookingPotHelmetRenderer() {
        this.helmet = CookingPotHelmetModel.createBodyLayer()
                .bakeRoot()
                .getChild("Head");
    }

    @Override
    public void render(
            @NonNull PoseStack poseStack,
            @NonNull SubmitNodeCollector submitNodeCollector,
            @NonNull ItemStack stack,
            @NonNull HumanoidRenderState state,
            @NonNull EquipmentSlot slot,
            int lightCoords,
            @NonNull HumanoidModel<HumanoidRenderState> contextModel
    ) {
        if (slot != EquipmentSlot.HEAD) {
            return;
        }

        poseStack.pushPose();

        // Position und Bewegung des Kopfes übernehmen
        contextModel.root().translateAndRotate(poseStack);
        contextModel.head.translateAndRotate(poseStack);

        // Topfhelm mit Originaltextur darstellen
        submitNodeCollector.submitModelPart(
                helmet,
                poseStack,
                RenderTypes.entityCutout(TEXTURE),
                lightCoords,
                OverlayTexture.NO_OVERLAY,
                null
        );

        poseStack.popPose();
    }
}