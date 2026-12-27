package zabeenia.buildersaviation.client.config;

import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.components.StringWidget;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

import zabeenia.buildersaviation.BuilderSAviationSurvivalFlight;
import zabeenia.buildersaviation.config.FlightConfig;

import java.io.IOException;

public final class FlightConfigScreen extends Screen {

    private final Screen parent;

    private final String[] keys = {
            "config.builders_aviation.flight_duration",
            "config.builders_aviation.cooldown",
            "config.builders_aviation.inactivity",
            "config.builders_aviation.slow_falling"
    };

    private final int[] maximums = {1440, 1440, 10080, 300};
    private final String[] values = new String[4];
    private final EditBox[] fields = new EditBox[4];

    private StringWidget errorMessage;

    public FlightConfigScreen(Screen parent) {
        super(Component.translatable("config.builders_aviation.title"));
        this.parent = parent;

        setValues(FlightConfig.load());
    }

    @Override
    protected void init() {

        int left = width / 2 - 140;
        int top = Math.max(10, (height - 200) / 2);

        // Überschrift
        addRenderableWidget(new StringWidget(
                left, top, 280, 20, title, font
        ));

        // Eingabefelder
        for (int i = 0; i < fields.length; i++) {

            final int index = i;
            int y = top + 28 + i * 24;

            Component label = Component.translatable(
                    keys[i]
            );

            addRenderableWidget(new StringWidget(
                    left, y, font.width(label), 20, label, font
            ));

            EditBox field = new EditBox(
                    font, left + 210, y, 70, 20, label
            );

            field.setMaxLength(5);
            field.setValue(values[i]);
            field.setResponder(value -> values[index] = value);

            fields[i] = addRenderableWidget(field);
        }

        // Hinweis zur Übernahme der Einstellungen
        addRenderableWidget(new StringWidget(
                left, top + 130, 280, 12,
                Component.translatable(
                        "config.builders_aviation.restart_required"
                ).withStyle(ChatFormatting.GRAY),
                font
        ));

        // Fehlermeldungen
        errorMessage = addRenderableWidget(new StringWidget(
                left, top + 144, 280, 12,
                Component.empty(), font
        ));

        // Standardwerte
        addRenderableWidget(Button.builder(
                Component.translatable("config.builders_aviation.reset"),
                _ -> resetValues()
        ).bounds(left, top + 166, 100, 20).build());

        // Abbrechen
        addRenderableWidget(Button.builder(
                Component.translatable("gui.cancel"),
                _ -> onClose()
        ).bounds(left + 105, top + 166, 85, 20).build());

        // Speichern und schließen
        addRenderableWidget(Button.builder(
                Component.translatable("gui.done"),
                _ -> saveConfig()
        ).bounds(left + 195, top + 166, 85, 20).build());
    }

    private void setValues(FlightConfig config) {
        values[0] = String.valueOf(config.flightMinutes());
        values[1] = String.valueOf(config.cooldownMinutes());
        values[2] = String.valueOf(config.inactivityMinutes());
        values[3] = String.valueOf(config.slowFallingSeconds());
    }

    private void resetValues() {

        setValues(FlightConfig.DEFAULT);

        for (int i = 0; i < fields.length; i++) {
            fields[i].setValue(values[i]);
        }

        errorMessage.setMessage(Component.empty());
    }

    private void saveConfig() {

        int[] numbers = new int[4];

        try {
            for (int i = 0; i < numbers.length; i++) {

                numbers[i] = Integer.parseInt(values[i]);

                if (numbers[i] < 1 || numbers[i] > maximums[i]) {
                    throw new NumberFormatException();
                }
            }

        } catch (NumberFormatException e) {
            errorMessage.setMessage(Component.translatable(
                    "config.builders_aviation.invalid_value"
            ).withStyle(ChatFormatting.RED));
            return;
        }

        FlightConfig config = new FlightConfig(
                numbers[0], numbers[1], numbers[2], numbers[3]
        );

        try {
            config.save();
            onClose();

        } catch (IOException e) {
            BuilderSAviationSurvivalFlight.LOGGER.error(
                    "Could not save Aviation config", e
            );

            errorMessage.setMessage(Component.translatable(
                    "config.builders_aviation.save_failed"
            ).withStyle(ChatFormatting.RED));
        }
    }

    @Override
    public void onClose() {
        Minecraft.getInstance().gui.setScreen(parent);
    }
}