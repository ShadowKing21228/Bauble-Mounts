package net.shadowking21.baublemounts.mixin;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.shadowking21.baublemounts.BMConfig;
import net.shadowking21.baublemounts.registry.ItemRegistry;
import net.shadowking21.baublemounts.utils.MountUtils;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Entity.class)
public class StartRidingMixin {

    //? if >=26 {
    /*@Inject(method = "startRiding(Lnet/minecraft/world/entity/Entity;ZZ)Z", at = @At("HEAD"), cancellable = true)
    private void baublemounts$onStartRiding(Entity entity, boolean force, boolean sendEvent, CallbackInfoReturnable<Boolean> cir) {
        baublemounts$capture(entity, cir);
    }
    *///?} else {
    @Inject(method = "startRiding(Lnet/minecraft/world/entity/Entity;Z)Z", at = @At("HEAD"), cancellable = true)
    private void baublemounts$onStartRiding(Entity entity, boolean force, CallbackInfoReturnable<Boolean> cir) {
        baublemounts$capture(entity, cir);
    }
    //?}

    @Unique
    private void baublemounts$capture(Entity entity, CallbackInfoReturnable<Boolean> cir) {
        if (!((Object) this instanceof Player player))
            return;

        var held = player.getMainHandItem();
        boolean fits = held.getItem() == ItemRegistry.BAUBLECOMMON.get() && entity instanceof LivingEntity
                || held.getItem() == ItemRegistry.VEHICLECOMMON.get() && !(entity instanceof LivingEntity);

        if (fits && !BMConfig.config.isBlacklisted(EntityType.getKey(entity.getType()).toString())
                && !MountUtils.hasMountTag(held) && !MountUtils.isMountBaubleEqualOnPlayer(player, entity)) {
            MountUtils.recordMountData(entity, player, held, InteractionHand.MAIN_HAND);
            cir.setReturnValue(true);
        }
    }
}
