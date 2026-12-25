package zabeenia.buildersaviation.client.mixin;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.core.Direction;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import zabeenia.buildersaviation.item.ModItems;

import java.util.EnumSet;
import java.util.List;

@Mixin(PlayerModel.class)
public abstract class PlayerModelMixin {

    @Unique
    private List<ModelPart.Cube> buildersaviation$originalHatCubes;

    @Unique
    private List<ModelPart.Cube> buildersaviation$modifiedHatCubes;

    @Inject(
            method = "setupAnim(Lnet/minecraft/client/renderer/entity/state/AvatarRenderState;)V",
            at = @At("TAIL")
    )
    private void buildersaviation$adjustHatLayer(
            AvatarRenderState state,
            CallbackInfo ci
    ) {
        PlayerModel model = (PlayerModel) (Object) this;

        ModelPartAccessor accessor =
                (ModelPartAccessor) (Object) model.hat;

        if (state.headEquipment.is(ModItems.AVIATOR_HELMET)) {

            if (buildersaviation$originalHatCubes == null) {
                buildersaviation$originalHatCubes =
                        accessor.buildersaviation$getCubes();

                if (buildersaviation$originalHatCubes.size() != 1) {
                    buildersaviation$originalHatCubes = null;
                    return;
                }

                buildersaviation$modifiedHatCubes = List.of(
                        new ModelPart.Cube(
                                32, 0,
                                -4.0F, -8.0F, -4.0F,
                                8.0F, 8.0F, 8.0F,
                                0.5F, 0.5F, 0.5F,
                                false,
                                64.0F, 64.0F,
                                EnumSet.of(
                                        Direction.NORTH,
                                        Direction.SOUTH,
                                        Direction.UP,
                                        Direction.DOWN
                                )
                        )
                );
            }

            accessor.buildersaviation$setCubes(
                    buildersaviation$modifiedHatCubes
            );

        } else if (buildersaviation$originalHatCubes != null) {

            accessor.buildersaviation$setCubes(
                    buildersaviation$originalHatCubes
            );
        }
    }
}