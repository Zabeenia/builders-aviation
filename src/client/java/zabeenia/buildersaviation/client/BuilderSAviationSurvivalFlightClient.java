package zabeenia.buildersaviation.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.ArmorRenderer;
import zabeenia.buildersaviation.client.renderer.AviatorHelmetRenderer;
import zabeenia.buildersaviation.client.renderer.CookingPotHelmetRenderer;
import zabeenia.buildersaviation.client.tooltip.FlightTooltipDisplay;
import zabeenia.buildersaviation.item.ModItems;

public class BuilderSAviationSurvivalFlightClient
        implements ClientModInitializer {

    @Override
    public void onInitializeClient() {

        // Dynamische Flugzeitanzeige registrieren
        FlightTooltipDisplay.initialize();

// Fliegerhelm registrieren
        ArmorRenderer.register(
                _ -> new AviatorHelmetRenderer(),
                ModItems.AVIATOR_HELMET
        );

// Topfhelm registrieren
        ArmorRenderer.register(
                _ -> new CookingPotHelmetRenderer(),
                ModItems.COOKING_POT_HELMET
        );
    }
}