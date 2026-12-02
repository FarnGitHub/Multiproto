package com.github.zr0n1.multiproto.mixin.network.packet.s2c.play;

import com.github.zr0n1.multiproto.protocol.ProtocolVersion;
import com.github.zr0n1.multiproto.protocol.ProtocolVersionManager;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.network.packet.s2c.play.ItemEntitySpawnS2CPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Slice;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;

@Mixin(ItemEntitySpawnS2CPacket.class)
public abstract class ItemEntitySpawnS2CPacketMixin {

    @WrapOperation(method = "read", at = @At(value = "INVOKE", target = "Ljava/io/DataInputStream;readShort()S"),
            slice = @Slice(from = @At(value = "INVOKE", target = "Ljava/io/DataInputStream;readByte()B")))
    private short redirectReadDamage(DataInputStream stream, Operation<Short> original) {
        return ProtocolVersionManager.isBefore(ProtocolVersion.BETA_8) ? 0 : original.call(stream);
    }

    @WrapOperation(method = "write", at = @At(value = "INVOKE", target = "Ljava/io/DataOutputStream;writeShort(I)V"),
            slice = @Slice(from = @At(value = "INVOKE", target = "Ljava/io/DataOutputStream;writeByte(I)V")))
    private void redirectWriteDamage(DataOutputStream stream, int value, Operation<Void> original) throws IOException {
        if (!ProtocolVersionManager.isBefore(ProtocolVersion.BETA_8)) original.call(stream, value);
    }

    @Inject(method = "size", at = @At("HEAD"), cancellable = true)
    private void size(CallbackInfoReturnable<Integer> cir) {
        if (ProtocolVersionManager.isBefore(ProtocolVersion.BETA_8)) cir.setReturnValue(22);
    }
}
