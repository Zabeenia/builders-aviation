package zabeenia.buildersaviation.flight;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Abilities;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.level.GameType;

import zabeenia.buildersaviation.config.FlightConfig;

public final class FlightController {

    private static int flightTimeTicks = 15 * 60 * 20;
    private static int cooldownTicks = 30 * 60 * 20;
    private static int slowFallingTicks = 10 * 20;
    private static long inactivityResetMillis = 60 * 60 * 1000L;

    public static void initialize() {

        // Konfiguration beim Serverstart laden
        ServerLifecycleEvents.SERVER_STARTING.register(_ -> {
            FlightConfig config = FlightConfig.load();

            flightTimeTicks = config.flightMinutes() * 60 * 20;
            cooldownTicks = config.cooldownMinutes() * 60 * 20;
            slowFallingTicks = config.slowFallingSeconds() * 20;
            inactivityResetMillis = config.inactivityMinutes() * 60 * 1000L;
        });

        ServerTickEvents.END_SERVER_TICK.register(server -> {
            for (ServerPlayer player : server.getPlayerList().getPlayers()) {
                tick(player);
                FlightEffectDisplay.update(player, flightTimeTicks);
            }
        });
    }

    private static void tick(ServerPlayer player) {

        FlightState state = player.getAttachedOrElse(
                FlightAttachments.FLIGHT_STATE,
                FlightState.INITIAL
        );

        long now = System.currentTimeMillis();

        // Cooldown
        if (state.cooldownTicks() > 0) {

            int remaining = state.cooldownTicks() - 1;

            FlightState nextState = remaining == 0
                    ? FlightState.INITIAL
                    : new FlightState(
                    state.usedFlightTicks(),
                    remaining,
                    state.lastFlightTimeMillis()
            );

            player.setAttached(
                    FlightAttachments.FLIGHT_STATE, nextState
            );

            updateFlightPermission(player, false);
            return;
        }

        // Inaktivitätsreset
        if (state.usedFlightTicks() > 0) {

            if (state.lastFlightTimeMillis() <= 0
                    || state.lastFlightTimeMillis() > now) {

                state = new FlightState(
                        state.usedFlightTicks(), 0, now
                );

                player.setAttached(
                        FlightAttachments.FLIGHT_STATE, state
                );

            } else if (now - state.lastFlightTimeMillis()
                    >= inactivityResetMillis) {

                state = FlightState.INITIAL;

                player.setAttached(
                        FlightAttachments.FLIGHT_STATE, state
                );
            }
        }

        // Nachträglich verkürztes Flugzeitlimit berücksichtigen
        if (state.usedFlightTicks() >= flightTimeTicks) {

            player.setAttached(
                    FlightAttachments.FLIGHT_STATE,
                    new FlightState(
                            state.usedFlightTicks(),
                            cooldownTicks,
                            state.lastFlightTimeMillis()
                    )
            );

            updateFlightPermission(player, false);
            return;
        }

        // Flugzeit
        boolean allowed =
                player.gameMode() == GameType.SURVIVAL
                        && player.isAlive()
                        && FlightEquipment.hasFlightEquipment(player)
                        && state.usedFlightTicks() < flightTimeTicks;

        // Flugzeitverbrauch
        if (allowed
                && player.getAttachedOrElse(
                FlightAttachments.FLIGHT_GRANTED, false)
                && player.getAbilities().flying
                && !player.onGround()) {

            int used = state.usedFlightTicks() + 1;

            int cooldown = used >= flightTimeTicks
                    ? cooldownTicks
                    : 0;

            player.setAttached(
                    FlightAttachments.FLIGHT_STATE,
                    new FlightState(used, cooldown, now)
            );

            if (cooldown > 0) {
                allowed = false;
            }
        }

        updateFlightPermission(player, allowed);
    }

    private static void updateFlightPermission(
            ServerPlayer player, boolean allowed
    ) {
        Abilities abilities = player.getAbilities();

        boolean grantedByUs = player.getAttachedOrElse(
                FlightAttachments.FLIGHT_GRANTED, false
        );

        if (player.isCreative() || player.isSpectator()) {

            if (grantedByUs) {
                player.setAttached(
                        FlightAttachments.FLIGHT_GRANTED, false
                );
            }

            return;
        }

        if (allowed) {

            if (!abilities.mayfly) {
                abilities.mayfly = true;

                player.setAttached(
                        FlightAttachments.FLIGHT_GRANTED, true
                );

                player.onUpdateAbilities();
            }

        } else if (grantedByUs) {

            boolean wasFlying = abilities.flying;

            abilities.mayfly = false;
            abilities.flying = false;

            player.setAttached(
                    FlightAttachments.FLIGHT_GRANTED, false
            );

            player.onUpdateAbilities();

            if (wasFlying && !player.onGround() && player.isAlive()) {

                player.addEffect(new MobEffectInstance(
                        MobEffects.SLOW_FALLING,
                        slowFallingTicks,
                        0
                ));
            }
        }
    }

    private FlightController() {
    }
}