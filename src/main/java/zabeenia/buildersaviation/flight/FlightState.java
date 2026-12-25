package zabeenia.buildersaviation.flight;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

public record FlightState(
        int usedFlightTicks,
        int cooldownTicks,
        long lastFlightTimeMillis
) {

    public static final FlightState INITIAL =
            new FlightState(0, 0, 0L);

    public static final Codec<FlightState> CODEC =
            RecordCodecBuilder.create(instance ->
                    instance.group(
                            Codec.INT.fieldOf("used_flight_ticks")
                                    .forGetter(FlightState::usedFlightTicks),

                            Codec.INT.fieldOf("cooldown_ticks")
                                    .forGetter(FlightState::cooldownTicks),

                            Codec.LONG.optionalFieldOf("last_flight_time", 0L)
                                    .forGetter(FlightState::lastFlightTimeMillis)

                    ).apply(instance, FlightState::new)
            );
}