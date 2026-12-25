package zabeenia.buildersaviation.mixin;

import net.minecraft.world.effect.MobEffectInstance;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import zabeenia.buildersaviation.effect.ModEffects;

@Mixin(MobEffectInstance.class)
public abstract class MobEffectInstanceMixin {

    @Inject(
            method = "tickDownDuration",
            at = @At("HEAD"),
            cancellable = true
    )
    private void buildersaviation$pauseAviationTimer(
            CallbackInfo ci
    ) {

        MobEffectInstance instance =
                (MobEffectInstance) (Object) this;

        // Flugzeitanzeige ausschließlich durch Flugsystem steuern
        if (instance.getEffect().equals(ModEffects.AVIATION)) {
            ci.cancel();
        }
    }
}