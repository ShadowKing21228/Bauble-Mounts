package net.shadowking21.baublemounts.mixin;

import net.minecraft.server.MinecraftServer;
import net.shadowking21.baublemounts.selftest.SelfTest;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.function.BooleanSupplier;

@Mixin(MinecraftServer.class)
public class SelfTestMixin {

    @Inject(method = "tickServer", at = @At("TAIL"))
    private void baublemounts$selfTest(BooleanSupplier hasTime, CallbackInfo ci) {
        SelfTest.tick((MinecraftServer) (Object) this);
    }
}
