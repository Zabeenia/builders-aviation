package zabeenia.buildersaviation.flight;

import net.fabricmc.fabric.api.attachment.v1.AttachmentRegistry;
import net.fabricmc.fabric.api.attachment.v1.AttachmentType;

import zabeenia.buildersaviation.BuilderSAviationSurvivalFlight;
import com.mojang.serialization.Codec;
import net.fabricmc.fabric.api.attachment.v1.AttachmentSyncPredicate;

public final class FlightAttachments {

    public static final AttachmentType<FlightState> FLIGHT_STATE =
            AttachmentRegistry.create(
                    BuilderSAviationSurvivalFlight.id("flight_state"),
                    builder -> builder
                            .initializer(() -> FlightState.INITIAL)
                            .persistent(FlightState.CODEC)
                            .copyOnDeath()
            );

    public static final AttachmentType<Boolean> FLIGHT_GRANTED =
            AttachmentRegistry.create(
                    BuilderSAviationSurvivalFlight.id("flight_granted"),
                    builder -> builder
                            .initializer(() -> false)
                            .persistent(Codec.BOOL)
                            .copyOnDeath()
            );

    // Synchronisierte Tooltip-Daten
    public static final AttachmentType<FlightTooltipState> FLIGHT_TOOLTIP_STATE =
            AttachmentRegistry.create(
                    BuilderSAviationSurvivalFlight.id("flight_tooltip_state"),
                    builder -> builder
                            .syncWith(
                                    FlightTooltipState.STREAM_CODEC,
                                    AttachmentSyncPredicate.targetOnly()
                            )
            );

    private FlightAttachments() {
    }

    public static void initialize() {
    }
}