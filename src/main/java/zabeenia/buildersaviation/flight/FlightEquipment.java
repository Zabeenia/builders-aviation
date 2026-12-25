package zabeenia.buildersaviation.flight;

import net.minecraft.core.component.DataComponents;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.equipment.Equippable;

import zabeenia.buildersaviation.tag.ModTags;

public final class FlightEquipment {

    private static final EquipmentSlot[] FLIGHT_SLOTS = {
            EquipmentSlot.HEAD,
            EquipmentSlot.CHEST,
            EquipmentSlot.LEGS,
            EquipmentSlot.FEET
    };

    public static boolean hasFlightEquipment(Player player) {

        for (EquipmentSlot slot : FLIGHT_SLOTS) {
            ItemStack stack = player.getItemBySlot(slot);

            if (!stack.is(ModTags.FLIGHT_EQUIPMENT)) {
                continue;
            }

            Equippable equippable =
                    stack.get(DataComponents.EQUIPPABLE);

            if (equippable != null && equippable.slot() == slot) {
                return true;
            }
        }

        return false;
    }

    private FlightEquipment() {
    }
}