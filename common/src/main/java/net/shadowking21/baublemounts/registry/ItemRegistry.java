package net.shadowking21.baublemounts.registry;

import dev.architectury.registry.registries.DeferredRegister;
import dev.architectury.registry.registries.RegistrySupplier;
import net.minecraft.world.item.Item;
import net.shadowking21.baublemounts.items.MountBauble;
//? if >=1.20 {
import dev.architectury.registry.CreativeTabRegistry;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.CreativeModeTabs;
//?} else {
/*import net.minecraft.core.Registry;
import net.minecraft.world.item.CreativeModeTab;
*///?}
//? if >=26 {
/*import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
*///?}

import static net.shadowking21.baublemounts.Baublemounts.MOD_ID;

public class ItemRegistry {

    //? if >=1.20 {
    static final DeferredRegister<Item> ITEMS = DeferredRegister.create(MOD_ID, Registries.ITEM);
    //?} else {
    /*static final DeferredRegister<Item> ITEMS = DeferredRegister.create(MOD_ID, Registry.ITEM_REGISTRY);
    *///?}

    public static final RegistrySupplier<MountBauble> BAUBLECOMMON = bauble("mount_bauble", "tooltip.baublemounts.shiftdesc", true);

    public static final RegistrySupplier<MountBauble> BAUBLEBROKEN = bauble("mount_bauble_broken", "tooltip.baublemounts.shiftdescbroken", false);

    public static final RegistrySupplier<MountBauble> VEHICLECOMMON = bauble("vehicle_bauble", "tooltip.baublemounts.vehicleshiftdesc", true);

    private static RegistrySupplier<MountBauble> bauble(String name, String descKey, boolean canReveal) {
        return ITEMS.register(name, () -> new MountBauble(properties(name), descKey, canReveal));
    }

    private static Item.Properties properties(String name) {
        //? if >=26 {
        /*return new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(MOD_ID, name))).stacksTo(1);
        *///?} else if >=1.20 {
        return new Item.Properties().stacksTo(1);
        //?} else {
        /*return new Item.Properties().tab(CreativeModeTab.TAB_TOOLS).stacksTo(1);
        *///?}
    }

    public static void init() {
        ITEMS.register();
        //? if >=1.20
        CreativeTabRegistry.append(CreativeModeTabs.TOOLS_AND_UTILITIES, BAUBLECOMMON, BAUBLEBROKEN, VEHICLECOMMON);
    }
}
