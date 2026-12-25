package zabeenia.buildersaviation.flight;

import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;

public record FlightTooltipState(
        int maxFlightSeconds,
        int remainingFlightSeconds,
        int remainingCooldownSeconds
) {

    // Netzwerkübertragung der Tooltip-Daten
    public static final StreamCodec<ByteBuf, FlightTooltipState> STREAM_CODEC =
            StreamCodec.composite(
                    ByteBufCodecs.VAR_INT, FlightTooltipState::maxFlightSeconds,
                    ByteBufCodecs.VAR_INT, FlightTooltipState::remainingFlightSeconds,
                    ByteBufCodecs.VAR_INT, FlightTooltipState::remainingCooldownSeconds,
                    FlightTooltipState::new
            );
}