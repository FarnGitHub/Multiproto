package com.github.zr0n1.multiproto.mixin.network.packet.s2c.play;

import com.github.zr0n1.multiproto.protocol.ProtocolVersion;
import com.github.zr0n1.multiproto.protocol.ProtocolVersionManager;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.network.packet.s2c.play.EntityEquipmentUpdateS2CPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Slice;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;

@Mixin(EntityEquipmentUpdateS2CPacket.class)
public abstract class EntityEquipmentUpdateS2CPacketMixin {

    @WrapOperation(method = "read", at = @At(value = "INVOKE",
            target = "Ljava/io/DataInputStream;readShort()S", ordinal = 2))
    private short redirectReadDamage(DataInputStream stream, Operation<Short> original) {
        return ProtocolVersionManager.isBefore(ProtocolVersion.BETA_8) ? 0 : original.call(stream);
    }

    @WrapOperation(method = "write", at = @At(value = "INVOKE", target = "Ljava/io/DataOutputStream;writeShort(I)V"),
            slice = @Slice(from = @At(value = "FIELD",
                    target = "Lnet/minecraft/network/packet/s2c/play/EntityEquipmentUpdateS2CPacket;itemRawId:I")))
    private void redirectWriteDamage(DataOutputStream stream, int value, Operation<Void> original) {
        if (!ProtocolVersionManager.isBefore(ProtocolVersion.BETA_8)) original.call(stream, value);
    }
}
