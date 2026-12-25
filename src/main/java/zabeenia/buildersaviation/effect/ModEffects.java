package zabeenia.buildersaviation.effect;

import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;

import zabeenia.buildersaviation.BuilderSAviationSurvivalFlight;

public final class ModEffects {

    public static final Holder<MobEffect> AVIATION =
            Registry.registerForHolder(
                    BuiltInRegistries.MOB_EFFECT,
                    BuilderSAviationSurvivalFlight.id("aviation"),
                    new FlightStatusEffect(
                            MobEffectCategory.BENEFICIAL,
                            0x80CFFF
                    )
            );

    public static final Holder<MobEffect> FLIGHT_COOLDOWN =
            Registry.registerForHolder(
                    BuiltInRegistries.MOB_EFFECT,
                    BuilderSAviationSurvivalFlight.id("flight_cooldown"),
                    new FlightStatusEffect(
                            MobEffectCategory.NEUTRAL,
                            0xA0A0A0
                    )
            );

    private static final class FlightStatusEffect extends MobEffect {

        private FlightStatusEffect(MobEffectCategory category, int color) {
            super(category, color);
        }
    }

    private ModEffects() {
    }

    public static void initialize() {
    }
}