package net.shadowking21.baublemounts.client;

import net.minecraft.client.Minecraft;
import net.minecraft.world.level.Level;
//? if <26
import net.minecraft.client.gui.screens.Screen;

public final class ClientHooks {

    public static boolean isShiftDown() {
        //? if >=26 {
        /*return Minecraft.getInstance().hasShiftDown();
        *///?} else {
        return Screen.hasShiftDown();
        //?}
    }

    public static Level level() {
        return Minecraft.getInstance().level;
    }
}
