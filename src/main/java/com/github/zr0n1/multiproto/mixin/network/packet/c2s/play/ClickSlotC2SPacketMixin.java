package com.github.zr0n1.multiproto.mixin.network.packet.c2s.play;

import com.github.zr0n1.multiproto.protocol.ProtocolVersion;
import com.github.zr0n1.multiproto.protocol.ProtocolVersionManager;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.network.packet.c2s.play.ClickSlotC2SPacket;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Slice;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;

@Mixin(ClickSlotC2SPacket.class)
public abstract class ClickSlotC2SPacketMixin {

    @WrapOperation(method = "read", at = @At(value = "INVOKE", target = "Ljava/io/DataInputStream;readShort()S", ordinal = 1),
            slice = @Slice(from = @At(value = "INVOKE", target = "Ljava/io/DataInputStream;readBoolean()Z")))
    private short redirectReadDamage(DataInputStream stream, Operation<Short> original) throws IOException {
        return ProtocolVersionManager.isBefore(ProtocolVersion.BETA_8) ? stream.readByte() : original.call(stream);
    }

    @WrapOperation(method = "read", at = @At(value = "INVOKE", target = "Ljava/io/DataInputStream;readBoolean()Z"))
    private boolean redirectReadHoldingShift(DataInputStream stream, Operation<Boolean> original) {
        return !ProtocolVersionManager.isBefore(ProtocolVersion.BETA_11) && original.call(stream);
    }

    @WrapOperation(method = "write", at = @At(value = "INVOKE", target = "Ljava/io/DataOutputStream;writeShort(I)V"),
            slice = @Slice(from = @At(value = "FIELD", target = "Lnet/minecraft/item/ItemStack;count:I", opcode = Opcodes.GETFIELD)))
    private void redirectWriteDamage(DataOutputStream stream, int value, Operation<Short> original) throws IOException {
        if (ProtocolVersionManager.isBefore(ProtocolVersion.BETA_8)) stream.writeByte(value);
        else original.call(stream, value);
    }

    @WrapOperation(method = "write", at = @At(value = "INVOKE", target = "Ljava/io/DataOutputStream;writeBoolean(Z)V"))
    private void redirectWriteHoldingShift(DataOutputStream instance, boolean value, Operation<Void> original) throws IOException {
        if (!ProtocolVersionManager.isBefore(ProtocolVersion.BETA_11)) original.call(instance, value);
    }

    @Inject(method = "size", at = @At("HEAD"), cancellable = true)
    private void size(CallbackInfoReturnable<Integer> cir) {
        if (ProtocolVersionManager.isBefore(ProtocolVersion.BETA_8)) cir.setReturnValue(10);
    }
}
