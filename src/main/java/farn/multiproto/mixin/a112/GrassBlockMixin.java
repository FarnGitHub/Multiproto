package farn.multiproto.mixin.a112;

import com.github.zr0n1.multiproto.Multiproto;
import com.github.zr0n1.multiproto.protocol.ProtocolVersionManager;
import net.minecraft.block.GrassBlock;
import net.minecraft.world.BlockView;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = GrassBlock.class, priority = 900)
public class GrassBlockMixin {

    @Inject(method = "getColorMultiplier", at = @At("HEAD"), cancellable = true)
    private static void applyGrassColorParity(BlockView view, int x, int y, int z, CallbackInfoReturnable<Integer> cir) {
        if (Multiproto.config.textureParity && ProtocolVersionManager.isA112()) {
            cir.setReturnValue(11272039);
        }
    }
}
