package net.shadowking21.baublemounts.mixin;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ResultSlot;
import net.minecraft.world.inventory.Slot;
import net.shadowking21.baublemounts.utils.CraftingUtils;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
//? if >=26 {
/*import net.minecraft.world.inventory.ContainerInput;
*///?} else {
import net.minecraft.world.inventory.ClickType;
//?}

@Mixin(AbstractContainerMenu.class)
public abstract class CraftResultMixin {

    @Inject(method = "doClick", at = @At("HEAD"))
    private void baublemounts$keepMountOnRepair(int slotId, int button,
            //? if >=26 {
            /*ContainerInput input,
            *///?} else {
            ClickType input,
            //?}
            Player player, CallbackInfo ci) {
        AbstractContainerMenu menu = (AbstractContainerMenu) (Object) this;

        if (slotId < 0 || slotId >= menu.slots.size())
            return;

        Slot slot = menu.slots.get(slotId);

        if (slot instanceof ResultSlot)
            CraftingUtils.copyMount(((ResultSlotAccessor) slot).baublemounts$craftSlots(), slot.getItem());
    }
}
