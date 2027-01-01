package zabeenia.buildersaviation.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.Identifier;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;

import zabeenia.buildersaviation.BuilderSAviationSurvivalFlight;
import zabeenia.buildersaviation.client.model.CookingPotHelmetModel;
import zabeenia.buildersaviation.item.ModItems;
import org.jspecify.annotations.NonNull;

public class CookingPotHelmetRenderer<
        S extends HumanoidRenderState,
        M extends HumanoidModel<S>>
        extends RenderLayer<S, M> {

    private static final Identifier TEXTURE =
            BuilderSAviationSurvivalFlight.id(
                    "textures/item/cooking_pot_helmet.png"
            );

    private final ModelPart helmet;

    public CookingPotHelmetRenderer(
            RenderLayerParent<S, M> parent
    ) {
        super(parent);

        this.helmet = CookingPotHelmetModel.createBodyLayer()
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
        // Nur bei ausgerüstetem Topfhelm darstellen
        if (!state.headEquipment.is(ModItems.COOKING_POT_HELMET)) {
            return;
        }

        poseStack.pushPose();

        // Position und Bewegung des Spielerkopfes übernehmen
        getParentModel().root().translateAndRotate(poseStack);
        getParentModel().head.translateAndRotate(poseStack);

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