package zabeenia.buildersaviation.client.tooltip;

import net.fabricmc.fabric.api.client.item.v1.ItemTooltipCallback;

import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;

import zabeenia.buildersaviation.flight.FlightAttachments;
import zabeenia.buildersaviation.flight.FlightTooltipState;
import zabeenia.buildersaviation.tag.ModTags;

import java.util.Locale;

public final class FlightTooltipDisplay {

    public static void initialize() {

        ItemTooltipCallback.EVENT.register((stack, _, _, lines) -> {

            // Nur Flugausrüstung berücksichtigen
            if (!stack.is(ModTags.FLIGHT_EQUIPMENT)) {
                return;
            }

            var player = Minecraft.getInstance().player;

            if (player == null) {
                return;
            }

            FlightTooltipState state =
                    player.getAttached(FlightAttachments.FLIGHT_TOOLTIP_STATE);

            // Auf synchronisierte Serverdaten warten
            if (state == null) {
                return;
            }

            // Abstand zur statischen Beschreibung
            lines.add(Component.empty());

            // Cooldown anzeigen
            if (state.remainingCooldownSeconds() > 0) {
                lines.add(Component.translatable(
                        "tooltip.builders_aviation.flight.cooldown",
                        formatTime(state.remainingCooldownSeconds())
                ).withStyle(ChatFormatting.RED));

                // Volle Flugzeit verfügbar
            } else if (state.remainingFlightSeconds() >= state.maxFlightSeconds()) {
                lines.add(Component.translatable(
                        "tooltip.builders_aviation.flight.available",
                        formatTime(state.remainingFlightSeconds())
                ).withStyle(ChatFormatting.GREEN));

                // Verbleibende Flugzeit anzeigen
            } else {
                lines.add(Component.translatable(
                        "tooltip.builders_aviation.flight.remaining",
                        formatTime(state.remainingFlightSeconds())
                ).withStyle(ChatFormatting.YELLOW));
            }
        });
    }

    private static String formatTime(int seconds) {
        return String.format(Locale.ROOT, "%02d:%02d",
                seconds / 60, seconds % 60);
    }

    private FlightTooltipDisplay() {
    }
}