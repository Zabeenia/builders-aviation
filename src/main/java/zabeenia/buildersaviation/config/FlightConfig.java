package zabeenia.buildersaviation.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonParseException;

import net.fabricmc.loader.api.FabricLoader;

import zabeenia.buildersaviation.BuilderSAviationSurvivalFlight;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public record FlightConfig(
        int flightMinutes,
        int cooldownMinutes,
        int inactivityMinutes,
        int slowFallingSeconds
) {

    public static final FlightConfig DEFAULT =
            new FlightConfig(15, 30, 60, 10);

    private static final Gson GSON =
            new GsonBuilder().setPrettyPrinting().create();

    private static final Path CONFIG_PATH =
            FabricLoader.getInstance().getConfigDir()
                    .resolve("builders_aviation.json");

    // Ungültige Einstellungen durch Standardwerte ersetzen
    public FlightConfig {
        flightMinutes = validate(flightMinutes, 1, 1440, 15);
        cooldownMinutes = validate(cooldownMinutes, 1, 1440, 30);
        inactivityMinutes = validate(inactivityMinutes, 1, 10080, 60);
        slowFallingSeconds = validate(slowFallingSeconds, 1, 300, 10);
    }

    private static int validate(int value, int min, int max, int fallback) {
        return value >= min && value <= max ? value : fallback;
    }

    // Konfiguration laden oder erstmalig erstellen
    public static FlightConfig load() {
        try {
            if (Files.notExists(CONFIG_PATH)) {
                DEFAULT.save();
                return DEFAULT;
            }

            FlightConfig config = GSON.fromJson(
                    Files.readString(CONFIG_PATH),
                    FlightConfig.class
            );

            return config != null ? config : DEFAULT;

        } catch (IOException | JsonParseException e) {
            BuilderSAviationSurvivalFlight.LOGGER.error(
                    "Could not load Aviation config", e
            );
            return DEFAULT;
        }
    }

    // Konfiguration speichern
    public void save() throws IOException {
        Files.createDirectories(CONFIG_PATH.getParent());
        Files.writeString(CONFIG_PATH, GSON.toJson(this));
    }
}