package net.shadowking21.baublemounts.fabric.selftest;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.shadowking21.baublemounts.utils.MountUtils;

public final class SelfTestSlots {

    public static void equip(Player player, ItemStack stack) {
        MountUtils.baublesHandler.updateMountBauble(player, stack);
    }

    public static ItemStack equipped(Player player) {
        return MountUtils.baublesHandler.getMountBauble(player);
    }
}
