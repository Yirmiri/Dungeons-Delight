package net.yirmiri.dungeonsdelight.core.mixin.diverdown;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.yirmiri.dungeonsdelight.common.util.data.DiverDownData;
import net.yirmiri.dungeonsdelight.common.util.misc.DDMixinUtil;
import net.yirmiri.dungeonsdelight.core.mixin.LivingEntityMixin;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Player.class)
public abstract class DiverDownPlayerMixin extends LivingEntityMixin {
    public DiverDownPlayerMixin(EntityType<?> entityType, Level level) { super(entityType, level); }

    @WrapOperation(method = "travel", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/player/Player;isSwimming()Z", ordinal = 0))
    private boolean dundelight$diverDownIntrSwim(Player instance, Operation<Boolean> original)
    {
        return original.call(instance) && !DiverDownData.isLavaSwimming(instance);
    }

    @Inject(method = "travel", at = @At("HEAD"))
    private void dundelight$diverDownHeadInject(CallbackInfo ci)
    {
        DDMixinUtil.divdownplayer((Player)(Object)this, this.jumping);
    }
}
