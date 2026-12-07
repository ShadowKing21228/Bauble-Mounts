package net.shadowking21.baublemounts.compat;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.ItemStack;
//? if >=1.21 {
/*import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.component.CustomData;
*///?}

public final class StackData {

    public static CompoundTag copy(ItemStack stack) {
        //? if >=1.21 {
        /*return stack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag();
        *///?} else {
        CompoundTag tag = stack.getTag();
        return tag == null ? new CompoundTag() : tag.copy();
        //?}
    }

    public static void set(ItemStack stack, CompoundTag tag) {
        //? if >=1.21 {
        /*CustomData.set(DataComponents.CUSTOM_DATA, stack, tag);
        *///?} else {
        stack.setTag(tag.isEmpty() ? null : tag);
        //?}
    }
}
