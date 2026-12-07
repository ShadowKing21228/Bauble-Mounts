package net.shadowking21.baublemounts.items;

import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.shadowking21.baublemounts.BMConfig;
import net.shadowking21.baublemounts.client.ClientHooks;
import net.shadowking21.baublemounts.compat.Compat;
import net.shadowking21.baublemounts.registry.KeyMapRegistry;
import net.shadowking21.baublemounts.utils.MountUtils;
//? if >=26 {
/*import net.minecraft.world.item.component.TooltipDisplay;
*///?} else {
import java.util.List;
//?}

import java.util.function.Consumer;

public class MountBauble extends Item {

    protected final String descKey;
    protected final boolean canReveal;

    public MountBauble(Properties properties, String descKey, boolean canReveal) {
        super(properties);
        this.descKey = descKey;
        this.canReveal = canReveal;
    }

    @Override
    public boolean isFoil(ItemStack itemStack) {
        return MountUtils.hasMountTag(itemStack);
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        ItemStack handItem = context.getItemInHand();

        if (canReveal && MountUtils.hasMountTag(handItem)) {

            MountUtils.createMountOn(handItem, context.getLevel(), context.getClickedPos());
            MountUtils.clearMountTag(handItem);

            if (BMConfig.config.destructionUponRelease && !context.getPlayer().isCreative())
                handItem.setCount(0);

            return InteractionResult.SUCCESS;
        }

        return InteractionResult.FAIL;
    }

    //? if >=26 {
    /*@Override
    public void appendHoverText(ItemStack stack, TooltipContext context, TooltipDisplay display, Consumer<Component> tooltip, TooltipFlag flag) {
        addTooltip(stack, ClientHooks.level(), tooltip);
    }
    *///?} else if >=1.21 {
    /*@Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
        addTooltip(stack, ClientHooks.level(), tooltip::add);
    }
    *///?} else {
    @Override
    public void appendHoverText(ItemStack stack, Level level, List<Component> tooltip, TooltipFlag flag) {
        addTooltip(stack, level, tooltip::add);
    }
    //?}

    private void addTooltip(ItemStack stack, Level level, Consumer<Component> tooltip) {
        BMConfig.reloadIfChanged();

        if (!BMConfig.config.isCustomTooltipRender)
            return;

        if (ClientHooks.isShiftDown()) {
            String key = "§e" + KeyMapRegistry.MOUNTSUMMON_KEY.getTranslatedKeyMessage().getString() + "§r.";
            for (String line : Compat.translatable(descKey, key).getString().split("\n")) {
                tooltip.accept(Compat.literal(line));
            }
        }

        else {
            tooltip.accept(Compat.translatable("tooltip.baublemounts.desc"));
        }

        if (level != null && MountUtils.hasMountTag(stack)) {

            var mountInBauble = MountUtils.createEntityType(stack, level);

            if (mountInBauble.isPresent()) {
                String name = mountInBauble.get().getDisplayName().getString().replace("[", " ").replace("]", " ");
                tooltip.accept(Compat.translatable("tooltip.baublemounts.getname", name));

                if (mountInBauble.get() instanceof LivingEntity living)
                    tooltip.accept(Compat.translatable("tooltip.baublemounts.gethealth", (living.getHealth() + " / " + living.getMaxHealth())));
            }
        }
    }
}
