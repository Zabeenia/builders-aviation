package zabeenia.buildersaviation.item;

import zabeenia.buildersaviation.BuilderSAviationSurvivalFlight;

import net.minecraft.ChatFormatting;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.component.ItemLore;
import net.minecraft.world.item.equipment.Equippable;
import net.minecraft.world.item.equipment.EquipmentAssets;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Items;

import java.util.List;

public class ModItems {

    public static final Item AVIATOR_HELMET = register(
            "aviator_helmet",
            new Item.Properties()
                    .stacksTo(1)
                    .component(
                            DataComponents.EQUIPPABLE,
                            Equippable.builder(EquipmentSlot.HEAD)
                                    .setAsset(ResourceKey.create(
                                            EquipmentAssets.ROOT_ID,
                                            BuilderSAviationSurvivalFlight.id("aviator_helmet")
                                    ))
                                    .setDamageOnHurt(false)
                                    .build()
                    )
                    // Übersetzbarer Item-Tooltip
                    .component(
                            DataComponents.LORE,
                            new ItemLore(List.of(
                                    Component.translatable("tooltip.builders_aviation.aviator_helmet.title")
                                            .withStyle(style -> style.withColor(ChatFormatting.AQUA).withItalic(false)),
                                    Component.translatable("tooltip.builders_aviation.aviator_helmet.description")
                                            .withStyle(style -> style.withColor(ChatFormatting.GRAY).withItalic(false)),
                                    Component.translatable("tooltip.builders_aviation.aviator_helmet.controls")
                                            .withStyle(style -> style.withColor(ChatFormatting.GRAY).withItalic(false))
                            ))
                    )
    );

    public static final Item COOKING_POT_HELMET = register(
            "cooking_pot_helmet",
            new Item.Properties()
                    .stacksTo(1)
                    .component(
                            DataComponents.EQUIPPABLE,
                            Equippable.builder(EquipmentSlot.HEAD)
                                    .setAsset(ResourceKey.create(
                                            EquipmentAssets.ROOT_ID,
                                            BuilderSAviationSurvivalFlight.id("cooking_pot_helmet")
                                    ))
                                    .setDamageOnHurt(false)
                                    .build()
                    )
                    // Übersetzbarer Easter-Egg-Tooltip
                    .component(
                            DataComponents.LORE,
                            new ItemLore(List.of(
                                    Component.translatable("tooltip.builders_aviation.cooking_pot_helmet.title")
                                            .withStyle(style -> style.withColor(ChatFormatting.AQUA).withItalic(false)),
                                    Component.translatable("tooltip.builders_aviation.cooking_pot_helmet.subtitle")
                                            .withStyle(style -> style.withColor(ChatFormatting.AQUA).withItalic(false)),
                                    Component.translatable("tooltip.builders_aviation.cooking_pot_helmet.description")
                                            .withStyle(style -> style.withColor(ChatFormatting.GRAY).withItalic(false)),
                                    Component.translatable("tooltip.builders_aviation.aviator_helmet.controls")
                                            .withStyle(style -> style.withColor(ChatFormatting.GRAY).withItalic(false))
                            ))
                    )
    );

    private static Item register(String name, Item.Properties properties) {

        ResourceKey<Item> key = ResourceKey.create(
                Registries.ITEM,
                BuilderSAviationSurvivalFlight.id(name)
        );

        return Registry.register(
                BuiltInRegistries.ITEM,
                key,
                new Item(properties.setId(key))
        );
    }

    public static void initialize() {
        BuilderSAviationSurvivalFlight.LOGGER.info("Registering Aviation Items");

        // Fliegerhelm hinter der Elytra einsortieren
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.TOOLS_AND_UTILITIES)
                .register(output -> output.insertAfter(Items.ELYTRA, AVIATOR_HELMET));
    }
}