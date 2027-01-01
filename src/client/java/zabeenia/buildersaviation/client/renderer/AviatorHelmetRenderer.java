package zabeenia.buildersaviation.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.component.DyedItemColor;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;

import zabeenia.buildersaviation.BuilderSAviationSurvivalFlight;
import zabeenia.buildersaviation.client.model.AviatorHelmetModel;
import zabeenia.buildersaviation.item.ModItems;
import org.jspecify.annotations.NonNull;

public class AviatorHelmetRenderer<
        S extends HumanoidRenderState,
        M extends HumanoidModel<S>>
        extends RenderLayer<S, M> {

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

    public AviatorHelmetRenderer(
            RenderLayerParent<S, M> parent
    ) {
        super(parent);

        this.helmet = AviatorHelmetModel.createBodyLayer()
                .bakeRoot()
                .getChild("Head");
    }

    @Override
    public void submit(
            @NonNull PoseStack poseStack,
            @NonNull SubmitNodeCollector submitNodeCollector,
            int lightCoords,
            S state,
            float yRot,
            float xRot
    ) {
        if (!state.headEquipment.is(ModItems.AVIATOR_HELMET)) {
            return;
        }

        poseStack.pushPose();

        getParentModel().root().translateAndRotate(poseStack);
        getParentModel().head.translateAndRotate(poseStack);

        // Gespeicherte Helmfarbe auslesen
        DyedItemColor dyedColor =
                state.headEquipment.get(DataComponents.DYED_COLOR);

        if (dyedColor == null) {

            // Ungefärbten Helm mit Originaltextur darstellen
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