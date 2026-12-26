package zabeenia.buildersaviation.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.LivingEntityRenderLayerRegistrationCallback;
import net.minecraft.client.renderer.entity.player.AvatarRenderer;

import zabeenia.buildersaviation.client.renderer.AviatorHelmetRenderer;
import zabeenia.buildersaviation.client.renderer.CookingPotHelmetRenderer;
import zabeenia.buildersaviation.client.tooltip.FlightTooltipDisplay;

public class BuilderSAviationSurvivalFlightClient
		implements ClientModInitializer {

	@Override
	public void onInitializeClient() {

		// Dynamische Flugzeitanzeige registrieren
		FlightTooltipDisplay.initialize();

		LivingEntityRenderLayerRegistrationCallback.EVENT.register(
				(_, entityRenderer, registrationHelper, _) -> {

					if (entityRenderer instanceof AvatarRenderer<?> avatarRenderer) {

						// Fliegerhelm registrieren
						registrationHelper.register(
								new AviatorHelmetRenderer(avatarRenderer)
						);

						// Topfhelm registrieren
						registrationHelper.register(
								new CookingPotHelmetRenderer(avatarRenderer)
						);
					}
				}
		);
	}
}