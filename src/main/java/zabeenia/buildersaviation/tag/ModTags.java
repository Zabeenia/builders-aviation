package zabeenia.buildersaviation.tag;

import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

import zabeenia.buildersaviation.BuilderSAviationSurvivalFlight;

public final class ModTags {

    public static final TagKey<Item> FLIGHT_EQUIPMENT =
            TagKey.create(
                    Registries.ITEM,
                    BuilderSAviationSurvivalFlight.id("flight_equipment")
            );

    private ModTags() {
    }
}