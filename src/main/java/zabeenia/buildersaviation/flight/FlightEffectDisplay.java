package zabeenia.buildersaviation.flight;

import net.minecraft.core.Holder;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.level.GameType;

import zabeenia.buildersaviation.effect.ModEffects;

public final class FlightEffectDisplay {

    private static final int TICKS_PER_SECOND = 20;

    public static void update(
            ServerPlayer player, int maxFlightTicks
    ) {

        FlightState state = player.getAttachedOrElse(
                FlightAttachments.FLIGHT_STATE,
                FlightState.INITIAL
        );

        // Tooltip-Daten synchronisieren
        syncTooltip(player, state, maxFlightTicks);

        int remainingFlightTicks = 0;
        int remainingCooldownTicks = 0;

        // Effekte nur im Survival-Modus anzeigen
        if (player.gameMode() == GameType.SURVIVAL
                && player.isAlive()) {

            // Verbleibende Wartezeit ermitteln
            if (state.cooldownTicks() > 0) {

                remainingCooldownTicks = state.cooldownTicks();

            } else if (FlightEquipment.hasFlightEquipment(player)
                    && player.getAttachedOrElse(
                    FlightAttachments.FLIGHT_GRANTED, false)) {

                // Verbleibende Flugzeit ermitteln
                remainingFlightTicks = Math.max(
                        0,
                        maxFlightTicks - state.usedFlightTicks()
                );

                // Flugzeitanzeige auf volle Sekunden aufrunden
                remainingFlightTicks =
                        roundUpToSeconds(remainingFlightTicks);
            }
        }

        // Statuseffekte synchronisieren
        syncEffect(
                player,
                ModEffects.AVIATION,
                remainingFlightTicks
        );

        syncEffect(
                player,
                ModEffects.FLIGHT_COOLDOWN,
                remainingCooldownTicks
        );
    }

    private static void syncTooltip(
            ServerPlayer player, FlightState state, int maxFlightTicks
    ) {
        // Anzeige auf volle Sekunden aufrunden
        FlightTooltipState next = new FlightTooltipState(
                roundUpToSeconds(maxFlightTicks) / TICKS_PER_SECOND,
                roundUpToSeconds(Math.max(0,
                        maxFlightTicks - state.usedFlightTicks())) / TICKS_PER_SECOND,
                roundUpToSeconds(state.cooldownTicks()) / TICKS_PER_SECOND
        );

        FlightTooltipState current =
                player.getAttached(FlightAttachments.FLIGHT_TOOLTIP_STATE);

        // Nur bei einer Änderung synchronisieren
        if (!next.equals(current)) {
            player.setAttached(
                    FlightAttachments.FLIGHT_TOOLTIP_STATE,
                    next
            );
        }
    }

    private static int roundUpToSeconds(int ticks) {

        return ((ticks + TICKS_PER_SECOND - 1)
                / TICKS_PER_SECOND) * TICKS_PER_SECOND;
    }

    private static void syncEffect(
            ServerPlayer player,
            Holder<MobEffect> effect,
            int duration
    ) {

        MobEffectInstance current = player.getEffect(effect);

        // Nicht mehr benötigten Effekt entfernen
        if (duration <= 0) {
            if (current != null) {
                player.removeEffect(effect);
            }
            return;
        }

        // Effekt nur bei einer Änderung aktualisieren
        if (current == null
                || current.getDuration() != duration) {

            player.forceAddEffect(
                    new MobEffectInstance(
                            effect,
                            duration,
                            0,
                            false,
                            false,
                            true
                    ),
                    null
            );
        }
    }

    private FlightEffectDisplay() {
    }
}