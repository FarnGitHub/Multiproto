package com.github.zr0n1.multiproto.mixin.uberbukkit.a112;

import com.github.zr0n1.multiproto.protocol.ProtocolVersionManager;
import com.github.zr0n1.multiproto.uberbukkit.a112.AlphaBiomeSource;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.dimension.OverworldDimension;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = OverworldDimension.class, priority = 500)
public class OverWorldDimensionMixin extends DimensionStubMixin {

    @Override
    public void multiproto_alphaBiomeSourceIfA112(CallbackInfo ci) {
        if(ProtocolVersionManager.isA112())
            this.biomeSource = new AlphaBiomeSource();
    }

    @Override
    public void multiproto_noSunsetIfA112(float timeOfDay, float tickDelta, CallbackInfoReturnable<Vec3d> cir) {
        if(this.biomeSource instanceof AlphaBiomeSource)
            cir.setReturnValue(null);
    }
}
