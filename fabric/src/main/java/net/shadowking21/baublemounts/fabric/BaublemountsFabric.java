package net.shadowking21.baublemounts.fabric;

import net.fabricmc.api.ModInitializer;
import net.shadowking21.baublemounts.Baublemounts;
import net.shadowking21.baublemounts.fabric.utils.FabricBaubleHandler;
import net.shadowking21.baublemounts.utils.MountUtils;

public final class BaublemountsFabric implements ModInitializer {
    @Override
    public void onInitialize() {
        MountUtils.baublesHandler = new FabricBaubleHandler();
        Baublemounts.init();
    }
}
