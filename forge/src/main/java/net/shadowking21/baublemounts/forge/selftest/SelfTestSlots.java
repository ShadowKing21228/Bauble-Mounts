package net.shadowking21.baublemounts.forge.selftest;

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
        //? if >=1.20 {
        return CuriosApi.getCuriosInventory(player).resolve().orElseThrow().getCurios().get("mountbauble").getStacks();
        //?} else {
        /*return CuriosApi.getCuriosHelper().getCuriosHandler(player).resolve().orElseThrow().getCurios().get("mountbauble").getStacks();
        *///?}
    }
}
