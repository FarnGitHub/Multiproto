package farn.multiproto.mixin.a112;

import com.github.zr0n1.multiproto.Multiproto;
import com.github.zr0n1.multiproto.protocol.ProtocolVersionManager;
import net.minecraft.world.biome.Biome;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Biome.class)
public class SkyColorMixin {

    @Inject(method = "getSkyColor", at = @At("HEAD"), cancellable = true)
    private static void applySkyColorParity(float temp, CallbackInfoReturnable<Integer> cir) {
        if (Multiproto.config.textureParity && ProtocolVersionManager.isA112()) {
            cir.setReturnValue(8961023);
        }
    }
}
