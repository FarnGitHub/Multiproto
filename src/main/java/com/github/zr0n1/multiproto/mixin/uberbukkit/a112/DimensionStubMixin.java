package com.github.zr0n1.multiproto.mixin.uberbukkit.a112;

import net.minecraft.util.math.Vec3d;
import net.minecraft.world.biome.source.BiomeSource;
import net.minecraft.world.dimension.Dimension;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@SuppressWarnings({"CancellableInjectionUsage", "NameDoesntMatchTargetClass"})
@Mixin(value = Dimension.class, priority = 500)
public class DimensionStubMixin {

    @Shadow
    public BiomeSource biomeSource;

    @Inject(method="initBiomeSource", at = @At(value = "RETURN"))
    public void multiproto_alphaBiomeSourceIfA112(CallbackInfo ci) {
    }

    @Inject(method="getBackgroundColor", at = @At("HEAD"), cancellable = true)
    public void multiproto_noSunsetIfA112(float timeOfDay, float tickDelta, CallbackInfoReturnable<Vec3d> cir) {
    }
}
