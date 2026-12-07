package net.shadowking21.baublemounts.events;

import dev.architectury.event.EventResult;
import dev.architectury.event.events.common.EntityEvent;
import dev.architectury.event.events.common.TickEvent;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.shadowking21.baublemounts.BMConfig;
import net.shadowking21.baublemounts.registry.ItemRegistry;
import net.shadowking21.baublemounts.utils.MountUtils;

public class MBEvents {

    public static void init()
    {
        onMountDead();
        onRidingPlayerDead();
        TickEvent.SERVER_POST.register(server -> BMConfig.reloadIfChanged());
    }

    private static void onMountDead()
    {
        EntityEvent.LIVING_DEATH.register((livingEntity, damageSource) -> {
            var passengerList = livingEntity.getPassengers();

            if (!passengerList.isEmpty())
            {
                for (Entity passenger : passengerList) {

                    if (passenger instanceof Player player && MountUtils.isMountBaubleEqualOnPlayer(player, livingEntity)) {

                        if (BMConfig.config.brokenBaubleAppearance) {
                            livingEntity.setHealth(livingEntity.getMaxHealth() > 10 ? 10 : livingEntity.getMaxHealth());
                            player.stopRiding();
                            ItemStack mountBauble = MountUtils.baublesHandler.getMountBauble(player);
                            MountUtils.baublesHandler.updateMountBauble(player, MountUtils.changeMountBauble(mountBauble, ItemRegistry.BAUBLEBROKEN.get()));
                        }
                        else
                            MountUtils.baublesHandler.updateMountBauble(player, ItemStack.EMPTY);
                    }
                }
            }
            return EventResult.pass();
        });
    }

    private static void onRidingPlayerDead()
    {
        EntityEvent.LIVING_DEATH.register((livingEntity, damageSource) -> {

            if (livingEntity instanceof Player player && player.getVehicle() != null && MountUtils.isMountBaubleEqualOnPlayer(player, player.getVehicle()))
            {
                player.stopRiding();
            }

            return EventResult.pass();
        });
    }
}
