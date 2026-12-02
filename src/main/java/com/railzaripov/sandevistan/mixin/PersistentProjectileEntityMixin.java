package com.railzaripov.sandevistan.mixin;

import com.railzaripov.sandevistan.SandevistanMod;
import net.minecraft.entity.projectile.PersistentProjectileEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PersistentProjectileEntity.class)
public abstract class PersistentProjectileEntityMixin {
    @Unique private int sandevistan$tickCounter;

    @Inject(method = "tick", at = @At("HEAD"), cancellable = true)
    private void sandevistan$slowProjectile(CallbackInfo ci) {
        PersistentProjectileEntity projectile = (PersistentProjectileEntity) (Object) this;
        if (!SandevistanMod.shouldSlowProjectile(projectile)) {
            sandevistan$tickCounter = 0;
            return;
        }
        // Run projectile physics once every three world ticks (approximately 1/3 speed).
        sandevistan$tickCounter++;
        if (sandevistan$tickCounter % 3 != 0) ci.cancel();
    }
}
