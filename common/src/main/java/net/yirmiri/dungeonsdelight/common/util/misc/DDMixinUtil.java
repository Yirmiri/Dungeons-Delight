package net.yirmiri.dungeonsdelight.common.util.misc;

import net.minecraft.core.BlockPos;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.animal.FlyingAnimal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.phys.Vec3;
import net.yirmiri.dungeonsdelight.common.util.data.DiverDownData;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

public class DDMixinUtil {
    /** Thanks, Mojang! */
    public static <T extends Mob> void fixRangedAttack(T me, CallbackInfoReturnable<Boolean> cir) {
        if (cir.getReturnValue() && me.getTarget() != null && !me.getTarget().isAlive()) cir.setReturnValue(false);
    }

    public static void divdownplayer(Player _this, boolean this_jumping) {
        if (DiverDownData.isLavaSwimming(_this) && !_this.isPassenger()) {
            double d3 = _this.getLookAngle().z;
            double d4 = d3 < -0.2 ? 0.2 : 0.1;
            if (d3 <= 0.0F || this_jumping || !_this.level().getBlockState(BlockPos.containing(_this.getX(), _this.getY(), _this.getZ())).getFluidState().isEmpty()) {
                Vec3 vec3 = _this.getDeltaMovement();
                _this.setDeltaMovement(vec3.add(0.0F, (d3 - vec3.y) * d4, 0.0F));
            }
        }
    }

    public static void divdowntest(LivingEntity self, Vec3 travelVector, boolean isAffectedByFluids, CallbackInfo ci) {
        LivingEntity /*me*/_this = self;//(LivingEntity)(Object)this;
        LivingEntity me = self;//(LivingEntity)(Object)this;
        FluidState fluidstate = _this.level().getFluidState(_this.blockPosition());

        if (_this.isInLava() && DiverDownData.isLavaSwimming(me) && /*_this.isAffectedByFluids()*/ isAffectedByFluids && !_this.canStandOnFluid(fluidstate)) {
            double d0 = 12;
            boolean flag = _this.getDeltaMovement().y <= (double)0.0F;
            if (flag && _this.hasEffect(MobEffects.SLOW_FALLING)) {
                d0 = 0.01;
            }

            double d9 = _this.getY();
            float f4 = _this.isSprinting() ? 1.0F : 1.5F;
            float f5 = 0.1F;
            float f6 = 9.0F;

            if (!_this.onGround()) { f6 *= 0.5F; }

            if (f6 > 0.0F) {
                f4 += (0.54600006F - f4) * f6 / 3.0F;
                f5 += (_this.getSpeed() - f5) * f6 / 3.0F;
            }

            _this.moveRelative(f5, travelVector);
            _this.move(MoverType.SELF, _this.getDeltaMovement());
            Vec3 vec36 = _this.getDeltaMovement();
            if (_this.horizontalCollision && _this.onClimbable()) {
                vec36 = new Vec3(vec36.x, 0.2, vec36.z);
            }

            _this.setDeltaMovement(vec36.multiply(f4, 0.8F, f4));
            Vec3 vec32 = _this.getFluidFallingAdjustedMovement(d0, false, _this.getDeltaMovement());
            _this.setDeltaMovement(vec32);
            //if (_this.horizontalCollision && _this.isFree(vec32.x, vec32.y + (double)0.6F - _this.getY() + d9, vec32.z)) {
            //    _this.setDeltaMovement(vec32.x, 0.3F, vec32.z);
            //}

            // This has to be calculated here since the rest of the loop is getting returned early
            me.calculateEntityAnimation(me instanceof FlyingAnimal);

            ci.cancel();
        }
    }
}
