package net.shadowking21.baublemounts.compat;

import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
//? if <1.19 {
/*import net.minecraft.network.chat.TextComponent;
import net.minecraft.network.chat.TranslatableComponent;
*///?}

public final class Compat {

    public static MutableComponent translatable(String key, Object... args) {
        //? if <1.19 {
        /*return new TranslatableComponent(key, args);
        *///?} else {
        return Component.translatable(key, args);
        //?}
    }

    public static MutableComponent literal(String text) {
        //? if <1.19 {
        /*return new TextComponent(text);
        *///?} else {
        return Component.literal(text);
        //?}
    }

    public static Level level(Entity entity) {
        //? if <1.20 {
        /*return entity.level;
        *///?} else {
        return entity.level();
        //?}
    }

    public static void startRiding(Entity passenger, Entity vehicle) {
        //? if >=26 {
        /*passenger.startRiding(vehicle, true, true);
        *///?} else {
        passenger.startRiding(vehicle, true);
        //?}
    }

    public static void playSound(Level level, BlockPos pos, SoundEvent sound) {
        level.playSound((Player) null, pos, sound, SoundSource.NEUTRAL, 1f, 1f);
    }

    public static boolean isOnCooldown(Player player, ItemStack stack) {
        //? if >=26 {
        /*return player.getCooldowns().isOnCooldown(stack);
        *///?} else {
        return player.getCooldowns().isOnCooldown(stack.getItem());
        //?}
    }

    public static void addCooldown(Player player, ItemStack stack, int ticks) {
        //? if >=26 {
        /*player.getCooldowns().addCooldown(stack, ticks);
        *///?} else {
        player.getCooldowns().addCooldown(stack.getItem(), ticks);
        //?}
    }
}
