package net.shadowking21.baublemounts;

import dev.architectury.platform.Platform;
import dev.architectury.utils.Env;
import net.shadowking21.baublemounts.events.MBEvents;
import net.shadowking21.baublemounts.registry.PacketRegistry;
import net.shadowking21.baublemounts.registry.ItemRegistry;
import net.shadowking21.baublemounts.registry.KeyMapRegistry;
import net.shadowking21.baublemounts.registry.SoundRegistry;

public final class Baublemounts {

    public static final String MOD_ID = "baublemounts";

    public static void init() {
        BMConfig.load();
        ItemRegistry.init();
        SoundRegistry.init();
        PacketRegistry.init();
        MBEvents.init();

        if (Platform.getEnvironment() == Env.CLIENT)
            clientInit();
    }

    public static void clientInit()
    {
        KeyMapRegistry.init();
    }
}
