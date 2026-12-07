package net.shadowking21.baublemounts.utils;

import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.IntArrayTag;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.shadowking21.baublemounts.BMConfig;
import net.shadowking21.baublemounts.compat.Compat;
import net.shadowking21.baublemounts.compat.EntityData;
import net.shadowking21.baublemounts.compat.StackData;
import net.shadowking21.baublemounts.registry.ItemRegistry;
import net.shadowking21.baublemounts.registry.SoundRegistry;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.function.Supplier;

public class MountUtils {

    public static Supplier<List<Item>> mountBaubles = () -> List.of(ItemRegistry.BAUBLECOMMON.get(), ItemRegistry.VEHICLECOMMON.get());

    public static final String MOUNT_TAG = "Mount";

    public static final String UUID_TAG = "ID";

    public static IBaublesHandler baublesHandler = null;

    public static boolean hasMountTag(ItemStack itemStack) {
        CompoundTag tag = StackData.copy(itemStack);
        return tag.get(UUID_TAG) instanceof IntArrayTag && tag.get(MOUNT_TAG) instanceof CompoundTag;
    }

    public static boolean isMountBaubleEqualOnPlayer(Player player, Entity entity) {
        ItemStack stack = baublesHandler.getMountBauble(player);

        if (stack.isEmpty() || !(StackData.copy(stack).get(UUID_TAG) instanceof IntArrayTag id))
            return false;

        return toUuid(id.getAsIntArray()).equals(entity.getUUID());
    }

    private static UUID toUuid(int[] parts) {
        if (parts.length != 4)
            return new UUID(0, 0);

        return new UUID((long) parts[0] << 32 | parts[1] & 0xFFFFFFFFL, (long) parts[2] << 32 | parts[3] & 0xFFFFFFFFL);
    }

    private static int[] toIntArray(UUID uuid) {
        long most = uuid.getMostSignificantBits();
        long least = uuid.getLeastSignificantBits();
        return new int[]{(int) (most >> 32), (int) most, (int) (least >> 32), (int) least};
    }

    public static void clearMountTag(ItemStack mountBauble) {
        CompoundTag tag = StackData.copy(mountBauble);
        tag.remove(MOUNT_TAG);
        tag.remove(UUID_TAG);
        StackData.set(mountBauble, tag);
    }

    public static Entity createMountOn(ItemStack itemStack, Level level, BlockPos pos) {
        Optional<Entity> mount = createEntityType(itemStack, level);

        mount.ifPresent(entity -> {
            entity.setPos(pos.getX(), pos.getY() + 1, pos.getZ());
            level.addFreshEntity(entity);
        });

        return mount.orElse(null);
    }

    public static Optional<Entity> createEntityType(ItemStack stack, Level level) {
        if (StackData.copy(stack).get(MOUNT_TAG) instanceof CompoundTag mount)
            return EntityData.create(mount, level);

        return Optional.empty();
    }

    public static void spawnRideMount(ServerPlayer player, ItemStack baubleMount) {
        spawnAndRide(player, baubleMount, false);
    }

    public static void spawnRideVehicle(ServerPlayer player, ItemStack baubleMount) {
        spawnAndRide(player, baubleMount, true);
    }

    private static void spawnAndRide(ServerPlayer player, ItemStack baubleMount, boolean copyRotation) {
        if (player.isPassenger()) {
            player.stopRiding();
            return;
        }

        if (Compat.isOnCooldown(player, baubleMount))
            return;

        Entity mount = createMountOn(baubleMount, Compat.level(player), player.getOnPos());

        if (mount == null)
            return;

        if (copyRotation) {
            mount.setYRot(player.getYRot());
            mount.setXRot(player.getXRot());
        }

        Compat.startRiding(player, mount);
        Compat.addCooldown(player, baubleMount, BMConfig.config.cooldownValue * 20);
        Compat.playSound(Compat.level(player), mount.getOnPos(), SoundRegistry.mountSummon.get());
    }

    public static boolean isMountBauble(Item item) {
        return mountBaubles.get().contains(item);
    }

    public static void recordMountData(Entity vehicle, Player player, ItemStack mountBauble, InteractionHand hand) {
        CompoundTag vehicleTag = EntityData.save(vehicle);

        ItemStack itemStack = mountBauble.copy();
        CompoundTag tag = StackData.copy(itemStack);
        tag.putIntArray(UUID_TAG, toIntArray(vehicle.getUUID()));
        tag.put(MOUNT_TAG, vehicleTag);
        StackData.set(itemStack, tag);

        player.setItemInHand(hand, itemStack);
        vehicle.remove(Entity.RemovalReason.CHANGED_DIMENSION);
    }

    public static void updateMountData(Entity vehicle, ItemStack mountBauble) {
        CompoundTag tag = StackData.copy(mountBauble);
        tag.put(MOUNT_TAG, EntityData.save(vehicle));
        StackData.set(mountBauble, tag);
    }

    public static ItemStack changeMountBauble(ItemStack mountBauble, Item newMountBauble) {
        ItemStack changed = new ItemStack(newMountBauble);
        StackData.set(changed, StackData.copy(mountBauble));
        return changed;
    }
}
