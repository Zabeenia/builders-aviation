package zabeenia.buildersaviation;

import net.fabricmc.api.ModInitializer;
import net.minecraft.resources.Identifier;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import zabeenia.buildersaviation.item.ModItems;
import zabeenia.buildersaviation.effect.ModEffects;
import zabeenia.buildersaviation.flight.FlightAttachments;
import zabeenia.buildersaviation.flight.FlightController;

public class BuilderSAviationSurvivalFlight implements ModInitializer {

	public static final String MOD_ID = "builders_aviation";
	public static final Logger LOGGER =
			LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {

		ModItems.initialize();
		ModEffects.initialize();
		FlightAttachments.initialize();
		FlightController.initialize();

		LOGGER.info("Builder's Aviation initialized!");
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}