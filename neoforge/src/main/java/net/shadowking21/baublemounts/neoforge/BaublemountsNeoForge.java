package net.shadowking21.baublemounts.neoforge;

import net.minecraft.world.entity.player.Player;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import net.shadowking21.baublemounts.Baublemounts;
import net.shadowking21.baublemounts.neoforge.utils.NeoForgeBaublesHandler;
import net.shadowking21.baublemounts.utils.MountUtils;
import top.theillusivec4.curios.api.event.CurioCanUnequipEvent;

@Mod(Baublemounts.MOD_ID)
public final class BaublemountsNeoForge {

    public BaublemountsNeoForge() {
        MountUtils.baublesHandler = new NeoForgeBaublesHandler();
        Baublemounts.init();
        NeoForge.EVENT_BUS.addListener(CurioCanUnequipEvent.class, this::onMountBaubleUnequip);
    }

    private void onMountBaubleUnequip(CurioCanUnequipEvent event) {
        if (event.getEntity() instanceof Player player
                && MountUtils.isMountBauble(event.getStack().getItem())
                && player.isPassenger()
                && MountUtils.isMountBaubleEqualOnPlayer(player, player.getVehicle()))
        {
            player.stopRiding();
        }
    }
}
