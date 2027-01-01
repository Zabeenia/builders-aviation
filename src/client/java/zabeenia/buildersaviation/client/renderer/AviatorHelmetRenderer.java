package zabeenia.buildersaviation.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;

import net.fabricmc.fabric.api.client.rendering.v1.ArmorRenderer;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.DyedItemColor;

import zabeenia.buildersaviation.BuilderSAviationSurvivalFlight;
import zabeenia.buildersaviation.client.model.AviatorHelmetModel;

import org.jspecify.annotations.NonNull;

public class AviatorHelmetRenderer implements ArmorRenderer {

    private static final Identifier TEXTURE =
            BuilderSAviationSurvivalFlight.id(
                    "textures/item/aviator_helmet.png"
            );

    private static final Identifier DYE_TEXTURE =
            BuilderSAviationSurvivalFlight.id(
                    "textures/item/aviator_helmet_dye.png"
            );

    private static final Identifier OVERLAY_TEXTURE =
            BuilderSAviationSurvivalFlight.id(
                    "textures/item/aviator_helmet_overlay.png"
            );

    private final ModelPart helmet;

    public AviatorHelmetRenderer() {
        this.helmet = AviatorHelmetModel.createBodyLayer()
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

        contextModel.root().translateAndRotate(poseStack);
        contextModel.head.translateAndRotate(poseStack);

        // Gespeicherte Helmfarbe auslesen
        DyedItemColor dyedColor =
                stack.get(DataComponents.DYED_COLOR);

        if (dyedColor == null) {

            // Originaltextur darstellen
            submitNodeCollector.submitModelPart(
                    helmet,
                    poseStack,
                    RenderTypes.entityCutout(TEXTURE),
                    lightCoords,
                    OverlayTexture.NO_OVERLAY,
                    null
            );

        } else {

            // Einfärbbare Helmflächen darstellen
            int color = 0xFF000000 | dyedColor.rgb();

            submitNodeCollector.submitModelPart(
                    helmet,
                    poseStack,
                    RenderTypes.entityCutout(DYE_TEXTURE),
                    lightCoords,
                    OverlayTexture.NO_OVERLAY,
                    null,
                    color
            );

            // Brille, Riemen und Polsterung unverändert darstellen
            submitNodeCollector.submitModelPart(
                    helmet,
                    poseStack,
                    RenderTypes.entityCutout(OVERLAY_TEXTURE),
                    lightCoords,
                    OverlayTexture.NO_OVERLAY,
                    null
            );
        }

        poseStack.popPose();
    }
}