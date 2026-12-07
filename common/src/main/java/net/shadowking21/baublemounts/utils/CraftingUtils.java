package net.shadowking21.baublemounts.utils;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.Container;
import net.minecraft.world.item.ItemStack;
import net.shadowking21.baublemounts.compat.StackData;
import net.shadowking21.baublemounts.registry.ItemRegistry;

public final class CraftingUtils {

    public static void copyMount(Container grid, ItemStack result) {
        if (result.getItem() != ItemRegistry.BAUBLECOMMON.get())
            return;

        for (int i = 0; i < grid.getContainerSize(); i++) {
            ItemStack ingredient = grid.getItem(i);
            if (ingredient.getItem() == ItemRegistry.BAUBLEBROKEN.get()) {
                CompoundTag tag = StackData.copy(result);
                tag.merge(StackData.copy(ingredient));
                StackData.set(result, tag);
                break;
            }
        }
    }
}
