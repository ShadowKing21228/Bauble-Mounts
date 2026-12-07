package net.shadowking21.baublemounts.registry;

import net.shadowking21.baublemounts.network.SendSpawnEntityC2S;
//? if >=1.21 {
/*import dev.architectury.networking.NetworkManager;
*///?} else {
import dev.architectury.networking.simple.MessageType;
import dev.architectury.networking.simple.SimpleNetworkManager;
import net.shadowking21.baublemounts.Baublemounts;
//?}

public interface PacketRegistry {

    //? if <1.21 {
    SimpleNetworkManager NETWORK_MANAGER = SimpleNetworkManager.create(Baublemounts.MOD_ID);

    MessageType sendSpawn = NETWORK_MANAGER.registerC2S("sendspawn", SendSpawnEntityC2S::new);
    //?}

    static void init() {
        //? if >=1.21 {
        /*NetworkManager.registerReceiver(NetworkManager.c2s(), SendSpawnEntityC2S.TYPE, SendSpawnEntityC2S.CODEC,
                (payload, context) -> context.queue(() -> SendSpawnEntityC2S.spawn(context.getPlayer())));
        *///?}
    }

    static void sendSpawnToServer() {
        //? if >=1.21 {
        /*NetworkManager.sendToServer(new SendSpawnEntityC2S());
        *///?} else {
        new SendSpawnEntityC2S().sendToServer();
        //?}
    }
}
