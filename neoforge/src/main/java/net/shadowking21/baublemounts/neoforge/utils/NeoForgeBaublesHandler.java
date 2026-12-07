package net.shadowking21.baublemounts.neoforge.utils;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.shadowking21.baublemounts.utils.IBaublesHandler;
import net.shadowking21.baublemounts.utils.MountUtils;
import top.theillusivec4.curios.api.CuriosApi;
import top.theillusivec4.curios.api.type.capability.ICuriosItemHandler;
import top.theillusivec4.curios.api.type.inventory.ICurioStacksHandler;
import top.theillusivec4.curios.api.type.inventory.IDynamicStackHandler;

import java.util.Optional;

public class NeoForgeBaublesHandler implements IBaublesHandler {

    @Override
    public ItemStack getMountBauble(Player player) {
        return inventory(player).map(curios -> {
            for (ICurioStacksHandler handler : curios.getCurios().values()) {
                IDynamicStackHandler stacks = handler.getStacks();
                for (int i = 0; i < stacks.getSlots(); i++) {
                    if (MountUtils.isMountBauble(stacks.getStackInSlot(i).getItem()))
                        return stacks.getStackInSlot(i);
                }
            }
            return ItemStack.EMPTY;
        }).orElse(ItemStack.EMPTY);
    }

    @Override
    public void updateMountBauble(Player player, ItemStack newMountBauble) {
        inventory(player).ifPresent(curios -> {
            for (ICurioStacksHandler handler : curios.getCurios().values()) {
                IDynamicStackHandler stacks = handler.getStacks();
                for (int i = 0; i < stacks.getSlots(); i++) {
                    if (MountUtils.isMountBauble(stacks.getStackInSlot(i).getItem())) {
                        stacks.setStackInSlot(i, newMountBauble);
                        return;
                    }
                }
            }
        });
    }

    private static Optional<ICuriosItemHandler> inventory(Player player) {
        return CuriosApi.getCuriosInventory(player);
    }
}
