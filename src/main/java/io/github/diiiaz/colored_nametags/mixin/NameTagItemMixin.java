package io.github.diiiaz.colored_nametags.mixin;

import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.DyedColorComponent;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.NameTagItem;
import net.minecraft.text.MutableText;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.math.ColorHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Objects;

import static io.github.diiiaz.colored_nametags.NameTagColorProvider.DEFAULT_NAME_COLOR;

@Mixin(NameTagItem.class)
public class NameTagItemMixin extends Item {

    public NameTagItemMixin(Settings settings) {
        super(settings);
    }

    @Inject(method = "useOnEntity", at = @At("HEAD"), cancellable = true)
    private void useOnEntity(ItemStack stack, PlayerEntity user, LivingEntity entity, Hand hand, CallbackInfoReturnable<ActionResult> cir) {
        if (!(entity instanceof PlayerEntity)) {
            if (!user.getWorld().isClient && entity.isAlive()) {

                entity.setCustomName(getNewName(stack, entity));

                if (entity instanceof MobEntity) {
                    ((MobEntity) entity).setPersistent();
                }
                stack.decrement(1);
            }
            cir.setReturnValue(ActionResult.success(user.getWorld().isClient));
            cir.cancel();
            return;
        }
        cir.setReturnValue(ActionResult.PASS);
        cir.cancel();
    }

    @Unique
    private MutableText getNewName(ItemStack stack, LivingEntity entity) {
        int color = ColorHelper.Argb.fullAlpha(DyedColorComponent.getColor(stack, DEFAULT_NAME_COLOR));
        Style style = Style.EMPTY.withColor(color);

        String nameText;
        if (stack.get(DataComponentTypes.CUSTOM_NAME) != null) {
            nameText = stack.getName().getString();
        } else {
            if (entity.hasCustomName()) {
                nameText = Objects.requireNonNull(entity.getCustomName()).getString();
            } else {
                nameText = entity.getName().getString();
            }
        }
        return Text.literal(nameText).setStyle(style);
    }

}