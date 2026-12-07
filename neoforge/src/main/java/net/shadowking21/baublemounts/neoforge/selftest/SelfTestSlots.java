package net.shadowking21.baublemounts.neoforge.selftest;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import top.theillusivec4.curios.api.CuriosApi;
import top.theillusivec4.curios.api.type.inventory.IDynamicStackHandler;

public final class SelfTestSlots {

    public static void equip(Player player, ItemStack stack) {
        slot(player).setStackInSlot(0, stack);
    }

    public static ItemStack equipped(Player player) {
        return slot(player).getStackInSlot(0);
    }

    private static IDynamicStackHandler slot(Player player) {
        var inventory = CuriosApi.getCuriosInventory(player).orElseThrow();
        //? if >=26 {
        /*if (inventory.getCurios().isEmpty()) {
            inventory.reset();
        }
        *///?}
        return inventory.getCurios().get("mountbauble").getStacks();
    }
}
