package net.shadowking21.baublemounts.registry;

import com.mojang.blaze3d.platform.InputConstants;
import dev.architectury.event.events.client.ClientTickEvent;
import dev.architectury.registry.client.keymappings.KeyMappingRegistry;
import net.minecraft.client.KeyMapping;
//? if >=26
/*import net.minecraft.resources.Identifier;*/

public class KeyMapRegistry {

    public static final KeyMapping MOUNTSUMMON_KEY = new KeyMapping(
            "key.baublemounts.mountsummon",
            //? if >=26 {
            /*InputConstants.KEY_R,
            KeyMapping.Category.register(Identifier.fromNamespaceAndPath("baublemounts", "main"))
            *///?} else {
            InputConstants.Type.KEYSYM,
            InputConstants.KEY_R,
            "key.categories.baublemounts"
            //?}
    );

    public static void init()
    {
        KeyMappingRegistry.register(MOUNTSUMMON_KEY);

        ClientTickEvent.CLIENT_POST.register(minecraft -> {
            while (MOUNTSUMMON_KEY.consumeClick()) {
                PacketRegistry.sendSpawnToServer();
            }
        });
    }
}
