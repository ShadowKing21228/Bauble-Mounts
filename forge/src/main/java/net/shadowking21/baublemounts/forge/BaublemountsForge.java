package net.shadowking21.baublemounts.forge;

import dev.architectury.platform.forge.EventBuses;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.shadowking21.baublemounts.Baublemounts;
import net.shadowking21.baublemounts.forge.event.BMForgeEvents;
import net.shadowking21.baublemounts.forge.utils.ForgeBaublesHandler;
import net.shadowking21.baublemounts.utils.MountUtils;
//? if <1.20 {
/*import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.fml.InterModComms;
import net.minecraftforge.fml.event.lifecycle.InterModEnqueueEvent;
import top.theillusivec4.curios.api.SlotTypeMessage;
*///?}

@Mod(Baublemounts.MOD_ID)
public final class BaublemountsForge {

    public BaublemountsForge() {
        EventBuses.registerModEventBus(Baublemounts.MOD_ID, FMLJavaModLoadingContext.get().getModEventBus());
        MountUtils.baublesHandler = new ForgeBaublesHandler();
        Baublemounts.init();
        MinecraftForge.EVENT_BUS.register(new BMForgeEvents());
        //? if <1.20
        /*FMLJavaModLoadingContext.get().getModEventBus().addListener(this::registerSlot);*/
    }

    //? if <1.20 {
    /*private void registerSlot(InterModEnqueueEvent event) {
        InterModComms.sendTo("curios", SlotTypeMessage.REGISTER_TYPE, () -> new SlotTypeMessage.Builder("mountbauble")
                .priority(10)
                .icon(new ResourceLocation("curios", "slot/empty_mount_bauble_slot"))
                .build());
    }
    *///?}
}
