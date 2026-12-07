package net.shadowking21.baublemounts.registry;

import dev.architectury.registry.registries.DeferredRegister;
import dev.architectury.registry.registries.RegistrySupplier;
import net.minecraft.sounds.SoundEvent;
//? if >=1.20 {
import net.minecraft.core.registries.Registries;
//?} else {
/*import net.minecraft.core.Registry;
*///?}
//? if >=26 {
/*import net.minecraft.resources.Identifier;
*///?} else {
import net.minecraft.resources.ResourceLocation;
//?}

import static net.shadowking21.baublemounts.Baublemounts.MOD_ID;

public class SoundRegistry {

    //? if >=1.20 {
    static final DeferredRegister<SoundEvent> SOUNDS = DeferredRegister.create(MOD_ID, Registries.SOUND_EVENT);
    //?} else {
    /*static final DeferredRegister<SoundEvent> SOUNDS = DeferredRegister.create(MOD_ID, Registry.SOUND_EVENT_REGISTRY);
    *///?}

    public static final RegistrySupplier<SoundEvent> mountSummon = sound("mount_summon");

    public static final RegistrySupplier<SoundEvent> mountUnsummon = sound("mount_unsummon");

    private static RegistrySupplier<SoundEvent> sound(String name) {
        return SOUNDS.register(name, () -> create(name));
    }

    private static SoundEvent create(String name) {
        //? if >=26 {
        /*return SoundEvent.createVariableRangeEvent(Identifier.fromNamespaceAndPath(MOD_ID, name));
        *///?} else if >=1.21 {
        /*return SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath(MOD_ID, name));
        *///?} else if >=1.20 {
        return SoundEvent.createVariableRangeEvent(new ResourceLocation(MOD_ID, name));
        //?} else {
        /*return new SoundEvent(new ResourceLocation(MOD_ID, name));
        *///?}
    }

    public static void init() {
        SOUNDS.register();
    }
}
