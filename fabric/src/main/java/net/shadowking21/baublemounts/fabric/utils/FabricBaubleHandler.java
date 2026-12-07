package net.shadowking21.baublemounts.fabric.utils;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.shadowking21.baublemounts.utils.IBaublesHandler;
//? if >=26 {
/*import eu.pb4.trinkets.api.TrinketInventory;
import eu.pb4.trinkets.api.TrinketsApi;
*///?} else {
import dev.emi.trinkets.api.TrinketInventory;
import dev.emi.trinkets.api.TrinketsApi;
//?}

import java.util.Optional;

public class FabricBaubleHandler implements IBaublesHandler {

    @Override
    public ItemStack getMountBauble(Player player) {
        return slot(player).map(inventory -> inventory.getItem(0)).orElse(ItemStack.EMPTY);
    }

    @Override
    public void updateMountBauble(Player player, ItemStack newMountBauble) {
        slot(player).ifPresent(inventory -> {
            inventory.setItem(0, newMountBauble);
            inventory.setChanged();
        });
    }

    private static Optional<TrinketInventory> slot(Player player) {
        //? if >=26 {
        /*return Optional.ofNullable(TrinketsApi.getAttachment(player))
                .map(attachment -> attachment.getInventory().get("legs"))
                .map(group -> group.get("mountbauble"));
        *///?} else {
        return TrinketsApi.getTrinketComponent(player)
                .map(component -> component.getInventory().get("legs"))
                .map(group -> group.get("mountbauble"));
        //?}
    }
}
