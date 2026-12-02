package com.github.zr0n1.multiproto.mixin.uberbukkit.a112;

import com.github.zr0n1.multiproto.Multiproto;
import com.github.zr0n1.multiproto.parity.optional.TextureParityHelper;
import com.github.zr0n1.multiproto.protocol.ProtocolVersionManager;
import net.minecraft.block.Block;
import net.minecraft.block.OreStorageBlock;
import net.minecraft.block.material.Material;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(OreStorageBlock.class)
public abstract class StorageBlockMixin extends Block {

    public StorageBlockMixin(int id, Material material) {
        super(id, material);
    }

    @Inject(method="getTexture", at = @At("HEAD"), cancellable = true)
    private void applyOreStorageBlockTexture(int side, CallbackInfoReturnable<Integer> cir) {
        if(Multiproto.config.parity.textureParity && ProtocolVersionManager.isA112() && side != 1) {
            int texture = (this.textureId - 22) * 2 + (side == 0 ? 0 : 1);
            cir.setReturnValue(TextureParityHelper.storageTexture[texture % 6]);
        }
    }
}
