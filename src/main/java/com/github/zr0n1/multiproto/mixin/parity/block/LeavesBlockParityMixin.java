package com.github.zr0n1.multiproto.mixin.parity.block;

import com.github.zr0n1.multiproto.protocol.ProtocolVersion;
import com.github.zr0n1.multiproto.protocol.ProtocolVersionManager;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Cancellable;
import net.minecraft.block.Block;
import net.minecraft.block.LeavesBlock;
import net.minecraft.block.material.Material;
import net.minecraft.world.BlockView;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LeavesBlock.class)
public abstract class LeavesBlockParityMixin extends Block {

    public LeavesBlockParityMixin(int id, Material material) {
        super(id, material);
    }

    @Inject(method = "getTexture", at = @At("HEAD"), cancellable = true)
    private void applyTextureParity(CallbackInfoReturnable<Integer> cir) {
        if (ProtocolVersionManager.isBeforeOrBukkitClient(ProtocolVersion.BETA_8))
            cir.setReturnValue(textureId);
    }

    @WrapOperation(method = "getColorMultiplier", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/BlockView;getBlockMeta(III)I"))
    private int applyColorParity(BlockView instance, int x, int y, int z, Operation<Integer> original, @Cancellable CallbackInfoReturnable<Integer> ci) {
        if (ProtocolVersionManager.isBeforeOrBukkitClient(ProtocolVersion.BETA_8))
            return 0;
        return original.call(instance, x, y, z);
    }
}
