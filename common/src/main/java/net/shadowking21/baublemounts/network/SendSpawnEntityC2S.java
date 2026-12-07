package net.shadowking21.baublemounts.network;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.shadowking21.baublemounts.registry.ItemRegistry;
import net.shadowking21.baublemounts.utils.MountUtils;
//? if >=1.21 {
/*import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
*///?} else {
import dev.architectury.networking.NetworkManager;
import dev.architectury.networking.simple.BaseC2SMessage;
import dev.architectury.networking.simple.MessageType;
import net.minecraft.network.FriendlyByteBuf;
import net.shadowking21.baublemounts.registry.PacketRegistry;
//?}
//? if >=26 {
/*import net.minecraft.resources.Identifier;
*///?} else if >=1.21 {
/*import net.minecraft.resources.ResourceLocation;
*///?}

//? if >=1.21 {
/*public record SendSpawnEntityC2S() implements CustomPacketPayload {
*///?} else {
public class SendSpawnEntityC2S extends BaseC2SMessage {
//?}

    //? if >=26 {
    /*public static final Type<SendSpawnEntityC2S> TYPE = new Type<>(Identifier.fromNamespaceAndPath("baublemounts", "sendspawn"));
    *///?} else if >=1.21 {
    /*public static final Type<SendSpawnEntityC2S> TYPE = new Type<>(ResourceLocation.fromNamespaceAndPath("baublemounts", "sendspawn"));
    *///?}

    //? if >=1.21 {
    /*public static final StreamCodec<RegistryFriendlyByteBuf, SendSpawnEntityC2S> CODEC = StreamCodec.unit(new SendSpawnEntityC2S());

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
    *///?} else {
    public SendSpawnEntityC2S() {}

    public SendSpawnEntityC2S(FriendlyByteBuf buf) {}

    @Override
    public MessageType getType() {
        return PacketRegistry.sendSpawn;
    }

    @Override
    public void write(FriendlyByteBuf buf) {}

    @Override
    public void handle(NetworkManager.PacketContext context) {
        spawn(context.getPlayer());
    }
    //?}

    public static void spawn(Player sender) {
        ServerPlayer player = (ServerPlayer) sender;
        ItemStack itemStack = MountUtils.baublesHandler.getMountBauble(player);

        if (!MountUtils.hasMountTag(itemStack))
            return;

        if (itemStack.getItem() == ItemRegistry.BAUBLECOMMON.get())
            MountUtils.spawnRideMount(player, itemStack);

        else if (itemStack.getItem() == ItemRegistry.VEHICLECOMMON.get())
            MountUtils.spawnRideVehicle(player, itemStack);
    }
}
