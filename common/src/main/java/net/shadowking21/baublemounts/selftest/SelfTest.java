package net.shadowking21.baublemounts.selftest;

import com.mojang.authlib.GameProfile;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.Connection;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.PacketFlow;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.network.ServerGamePacketListenerImpl;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.inventory.CraftingMenu;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.shadowking21.baublemounts.BMConfig;
import net.shadowking21.baublemounts.compat.Compat;
import net.shadowking21.baublemounts.compat.EntityData;
import net.shadowking21.baublemounts.network.SendSpawnEntityC2S;
import net.shadowking21.baublemounts.registry.ItemRegistry;
import net.shadowking21.baublemounts.utils.MountUtils;
//? if >=1.21 {
/*import net.minecraft.server.level.ClientInformation;
import net.minecraft.server.network.CommonListenerCookie;
*///?}
//? if >=26 {
/*import net.minecraft.world.inventory.ContainerInput;
*///?} else {
import net.minecraft.world.inventory.ClickType;
//?}
//? if <1.20
/*import net.minecraft.world.damagesource.DamageSource;*/

import java.util.List;
import java.util.UUID;

public final class SelfTest {

    private static final BlockPos ORIGIN = new BlockPos(8, 200, 8);

    private static int ticks;
    private static int failures;
    private static MinecraftServer server;
    private static ServerLevel level;
    private static ServerPlayer player;

    public static void tick(MinecraftServer current) {
        ticks++;
        if (ticks == 1) {
            current.overworld().setChunkForced(0, 0, true);
        }
        if (ticks != 100)
            return;

        server = current;
        level = current.overworld();

        run("player setup", SelfTest::setup);
        run("capture mount", SelfTest::captureMount);
        run("summon and dismount", SelfTest::summonAndDismount);
        run("release by use", SelfTest::release);
        run("release keeps bauble", SelfTest::releaseKeeps);
        run("vehicle key", SelfTest::vehicle);
        run("mount death breaks bauble", SelfTest::deathBreaks);
        run("mount death removes bauble", SelfTest::deathRemoves);
        run("recipe mount bauble", () -> recipe(ItemRegistry.BAUBLECOMMON.get(),
                null, Items.GOLD_INGOT, Items.IRON_INGOT,
                Items.GOLD_INGOT, Items.DIAMOND, Items.GOLD_INGOT,
                null, Items.GOLD_INGOT, null));
        run("recipe vehicle key", () -> recipe(ItemRegistry.VEHICLECOMMON.get(),
                Items.REDSTONE, Items.DIAMOND, Items.REDSTONE,
                Items.REDSTONE, Items.IRON_INGOT, Items.REDSTONE,
                Items.REDSTONE, Items.MINECART, Items.REDSTONE));
        run("repair keeps mount (click)", () -> repair(false));
        run("repair keeps mount (shift-click)", () -> repair(true));

        run("blacklisted mount is not captured", SelfTest::blacklist);
        run("config file reloads", SelfTest::reload);

        System.out.println("SELFTEST DONE failures=" + failures);
        current.halt(false);
    }

    private interface Step {
        void run() throws Exception;
    }

    private static void run(String name, Step step) {
        try {
            reset();
            step.run();
            System.out.println("SELFTEST PASS " + name);
        } catch (Throwable throwable) {
            failures++;
            System.out.println("SELFTEST FAIL " + name + ": " + throwable);
            throwable.printStackTrace(System.out);
        }
    }

    private static void check(boolean condition, String message) {
        if (!condition)
            throw new AssertionError(message);
    }

    private static void reset() throws Exception {
        BMConfig.config = new BMConfig();
        if (player == null)
            return;

        if (player.isPassenger())
            player.stopRiding();

        for (Entity entity : level.getEntitiesOfClass(Entity.class, new AABB(ORIGIN).inflate(20), e -> e != player))
            entity.remove(Entity.RemovalReason.DISCARDED);

        player.setItemInHand(InteractionHand.MAIN_HAND, ItemStack.EMPTY);
        equip(ItemStack.EMPTY);
        cooldown();
        player.setPos(ORIGIN.getX() + 0.5, ORIGIN.getY(), ORIGIN.getZ() + 0.5);
    }

    private static void cooldown() {
        for (int i = 0; i < 200; i++)
            player.getCooldowns().tick();
    }

    private static void setup() throws Exception {
        if (player != null)
            return;

        GameProfile profile = new GameProfile(UUID.nameUUIDFromBytes("selftest".getBytes()), "selftest");
        //? if >=1.21 {
        /*ServerPlayer created = new ServerPlayer(server, level, profile, ClientInformation.createDefault());
        *///?} else if >=1.20 {
        ServerPlayer created = new ServerPlayer(server, level, profile);
        //?} else if >=1.19 {
        /*ServerPlayer created = new ServerPlayer(server, level, profile, null);
        *///?} else {
        /*ServerPlayer created = new ServerPlayer(server, level, profile);
        *///?}
        Connection connection = new Connection(PacketFlow.SERVERBOUND);
        //? if >=1.21 {
        /*created.connection = new ServerGamePacketListenerImpl(server, connection, created, CommonListenerCookie.createInitial(profile, false)) {
            @Override
            public void send(Packet<?> packet) {
            }
        };
        *///?} else {
        created.connection = new ServerGamePacketListenerImpl(server, connection, created) {
            @Override
            public void send(Packet<?> packet) {
            }
        };
        //?}
        created.setPos(ORIGIN.getX() + 0.5, ORIGIN.getY(), ORIGIN.getZ() + 0.5);
        level.addNewPlayer(created);
        player = created;
    }

    private static void equip(ItemStack stack) throws Exception {
        slots()
                .getMethod("equip", net.minecraft.world.entity.player.Player.class, ItemStack.class)
                .invoke(null, player, stack);
    }

    private static Class<?> slots() throws ClassNotFoundException {
        for (String loader : List.of("fabric", "forge", "neoforge")) {
            try {
                return Class.forName("net.shadowking21.baublemounts." + loader + ".selftest.SelfTestSlots");
            } catch (ClassNotFoundException ignored) {
            }
        }
        throw new ClassNotFoundException("SelfTestSlots");
    }

    private static ItemStack slot() {
        return MountUtils.baublesHandler.getMountBauble(player);
    }

    private static ItemStack held() {
        return player.getMainHandItem();
    }

    private static Entity spawn(String id) {
        CompoundTag tag = new CompoundTag();
        tag.putString("id", id);
        Entity entity = EntityData.create(tag, level).orElseThrow(() -> new AssertionError("cannot create " + id));
        entity.setPos(ORIGIN.getX() + 1.5, ORIGIN.getY(), ORIGIN.getZ() + 0.5);
        check(level.addFreshEntity(entity), "entity not added " + id);
        return entity;
    }

    private static ItemStack captured(Item bauble, String id) {
        player.setItemInHand(InteractionHand.MAIN_HAND, new ItemStack(bauble));
        Entity entity = spawn(id);
        if (entity instanceof LivingEntity living)
            living.setHealth(7);
        player.startRiding(entity);
        check(entity.isRemoved(), "entity was not absorbed");
        check(MountUtils.hasMountTag(held()), "item has no mount data");
        check(!player.isPassenger(), "player is riding after capture");
        ItemStack result = held().copy();
        player.setItemInHand(InteractionHand.MAIN_HAND, ItemStack.EMPTY);
        return result;
    }

    private static Entity summon(ItemStack bauble) throws Exception {
        equip(bauble);
        check(!slot().isEmpty(), "bauble is not visible in the slot");
        SendSpawnEntityC2S.spawn(player);
        Entity vehicle = player.getVehicle();
        check(vehicle != null, "player is not riding after summon");
        return vehicle;
    }

    private static void captureMount() {
        captured(ItemRegistry.BAUBLECOMMON.get(), "minecraft:horse");
    }

    private static void summonAndDismount() throws Exception {
        ItemStack bauble = captured(ItemRegistry.BAUBLECOMMON.get(), "minecraft:horse");
        LivingEntity horse = (LivingEntity) summon(bauble);
        check(horse.getHealth() == 7, "health not restored: " + horse.getHealth());
        check(Compat.isOnCooldown(player, slot()), "no cooldown after summon");
        horse.setHealth(3);
        player.stopRiding();
        check(horse.isRemoved(), "mount stayed in world after dismount");
        check(MountUtils.hasMountTag(slot()), "slot bauble lost mount data");
        cooldown();
        LivingEntity again = (LivingEntity) summon(slot().copy());
        check(again.getHealth() == 3, "state not saved on dismount: " + again.getHealth());
    }

    private static void use() {
        BlockPos block = ORIGIN.below();
        held().useOn(new UseOnContext(player, InteractionHand.MAIN_HAND,
                new BlockHitResult(Vec3.atCenterOf(block), Direction.UP, block, false)));
    }

    private static int horses() {
        return level.getEntitiesOfClass(Entity.class, new AABB(ORIGIN).inflate(20),
                e -> e.getType().toString().contains("horse")).size();
    }

    private static void release() {
        ItemStack bauble = captured(ItemRegistry.BAUBLECOMMON.get(), "minecraft:horse");
        player.setItemInHand(InteractionHand.MAIN_HAND, bauble);
        use();
        check(horses() == 1, "horses after release: " + horses());
        check(held().isEmpty(), "bauble not destroyed");
    }

    private static void releaseKeeps() {
        ItemStack bauble = captured(ItemRegistry.BAUBLECOMMON.get(), "minecraft:horse");
        BMConfig.config.destructionUponRelease = false;
        player.setItemInHand(InteractionHand.MAIN_HAND, bauble);
        use();
        check(horses() == 1, "horses after release: " + horses());
        check(!held().isEmpty() && !MountUtils.hasMountTag(held()), "bauble should stay empty");
    }

    private static void vehicle() throws Exception {
        ItemStack key = captured(ItemRegistry.VEHICLECOMMON.get(), "minecraft:minecart");
        Entity cart = summon(key);
        player.stopRiding();
        check(cart.isRemoved(), "vehicle stayed in world after dismount");
        check(MountUtils.hasMountTag(slot()), "key lost vehicle data");
    }

    private static void die(LivingEntity entity) {
        //? if >=1.20 {
        entity.die(entity.damageSources().generic());
        //?} else {
        /*entity.die(DamageSource.GENERIC);
        *///?}
    }

    private static void deathBreaks() throws Exception {
        ItemStack bauble = captured(ItemRegistry.BAUBLECOMMON.get(), "minecraft:horse");
        die((LivingEntity) summon(bauble));
        check(!player.isPassenger(), "player still riding dead mount");
        ItemStack broken = equipped();
        check(broken.getItem() == ItemRegistry.BAUBLEBROKEN.get(), "slot holds " + broken);
        check(MountUtils.hasMountTag(broken), "broken bauble lost mount data");
    }

    private static void deathRemoves() throws Exception {
        ItemStack bauble = captured(ItemRegistry.BAUBLECOMMON.get(), "minecraft:horse");
        BMConfig.config.brokenBaubleAppearance = false;
        die((LivingEntity) summon(bauble));
        check(equipped().isEmpty(), "slot holds " + equipped());
    }

    private static ItemStack equipped() throws Exception {
        return (ItemStack) slots()
                .getMethod("equipped", net.minecraft.world.entity.player.Player.class)
                .invoke(null, player);
    }

    private static CraftingMenu table(ItemStack... grid) {
        CraftingMenu menu = new CraftingMenu(1, player.getInventory(), ContainerLevelAccess.create(level, ORIGIN));
        player.containerMenu = menu;
        for (int i = 0; i < grid.length; i++)
            menu.getSlot(i + 1).set(grid[i]);
        return menu;
    }

    private static void recipe(Item result, Item... grid) {
        ItemStack[] stacks = new ItemStack[grid.length];
        for (int i = 0; i < grid.length; i++)
            stacks[i] = grid[i] == null ? ItemStack.EMPTY : new ItemStack(grid[i]);
        CraftingMenu menu = table(stacks);
        check(menu.getSlot(0).getItem().getItem() == result, "result is " + menu.getSlot(0).getItem());
    }

    private static void repair(boolean shift) {
        ItemStack broken = MountUtils.changeMountBauble(captured(ItemRegistry.BAUBLECOMMON.get(), "minecraft:horse"), ItemRegistry.BAUBLEBROKEN.get());
        player.getInventory().clearContent();
        Item gem = echoShard();
        ItemStack[] grid = new ItemStack[9];
        for (int i = 0; i < 9; i++)
            grid[i] = new ItemStack(Items.GOLD_NUGGET);
        grid[4] = broken;
        grid[7] = new ItemStack(gem);
        CraftingMenu menu = table(grid);
        check(menu.getSlot(0).getItem().getItem() == ItemRegistry.BAUBLECOMMON.get(), "no repair result: " + menu.getSlot(0).getItem());
        ItemStack crafted = ItemStack.EMPTY;
        //? if >=26 {
        /*menu.clicked(0, 0, shift ? ContainerInput.QUICK_MOVE : ContainerInput.PICKUP, player);
        *///?} else {
        menu.clicked(0, 0, shift ? ClickType.QUICK_MOVE : ClickType.PICKUP, player);
        //?}
        if (shift) {
            for (int i = 0; i < player.getInventory().getContainerSize(); i++) {
                if (player.getInventory().getItem(i).getItem() == ItemRegistry.BAUBLECOMMON.get())
                    crafted = player.getInventory().getItem(i);
            }
        } else {
            crafted = menu.getCarried();
        }
        check(!crafted.isEmpty(), "nothing was crafted");
        check(MountUtils.hasMountTag(crafted), "repaired bauble lost the mount");
        player.containerMenu = player.inventoryMenu;
    }

    private static void blacklist() {
        BMConfig.config.mountList = List.of("minecraft:horse");
        player.setItemInHand(InteractionHand.MAIN_HAND, new ItemStack(ItemRegistry.BAUBLECOMMON.get()));
        Entity horse = spawn("minecraft:horse");
        player.startRiding(horse);
        check(!horse.isRemoved(), "blacklisted horse was absorbed");
        check(!MountUtils.hasMountTag(held()), "item has mount data");
    }

    private static void reload() throws Exception {
        java.nio.file.Path file = dev.architectury.platform.Platform.getConfigFolder().resolve("baublemounts.yml");
        String original = java.nio.file.Files.readString(file);
        try {
            java.nio.file.Files.writeString(file, "cooldown-value: 42\n");
            Thread.sleep(1100);
            BMConfig.reloadIfChanged();
            check(BMConfig.config.cooldownValue == 42, "cooldown is " + BMConfig.config.cooldownValue);
        } finally {
            java.nio.file.Files.writeString(file, original);
            BMConfig.load();
        }
    }

    private static Item echoShard() {
        //? if >=1.19 {
        return Items.ECHO_SHARD;
        //?} else {
        /*return Items.AMETHYST_SHARD;
        *///?}
    }
}
