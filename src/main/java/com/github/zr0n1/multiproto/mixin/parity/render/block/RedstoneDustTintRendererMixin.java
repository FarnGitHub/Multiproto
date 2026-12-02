package com.github.zr0n1.multiproto.mixin.parity.render.block;

import com.github.zr0n1.multiproto.Multiproto;
import com.github.zr0n1.multiproto.protocol.ProtocolVersion;
import com.github.zr0n1.multiproto.protocol.ProtocolVersionManager;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.block.BlockRenderManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(BlockRenderManager.class)
public abstract class RedstoneDustTintRendererMixin {

    @WrapOperation(method = "renderRedstoneDust", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/client/render/Tessellator;color(FFF)V", ordinal = 0))
    private void applyTintParity(Tessellator instance, float r, float g, float b, Operation<Void> original, @Local(name = "var8") float luminance, @Local(name = "var6") int meta) {
        if(Multiproto.config.parity.textureParity) {
            if ((ProtocolVersionManager.isBeforeOrBukkitClient(ProtocolVersion.BETA_11)) && meta == 0)
                r = 0F;
            if ((ProtocolVersionManager.isBeforeOrBukkitClient(ProtocolVersion.BETA_9)))
                r = g = b = luminance;
        }
        original.call(instance, r, g, b);
    }
}
