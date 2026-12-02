package com.github.zr0n1.multiproto.mixin.network.packet.s2c.play;

import com.github.zr0n1.multiproto.protocol.ProtocolVersion;
import com.github.zr0n1.multiproto.protocol.ProtocolVersionManager;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.network.packet.s2c.play.LivingEntitySpawnS2CPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.util.ArrayList;
import java.util.List;

@Mixin(LivingEntitySpawnS2CPacket.class)
public abstract class LivingEntitySpawnS2CPacketMixin {

    @WrapOperation(method = "read", at = @At(value = "INVOKE", target =
            "Lnet/minecraft/entity/data/DataTracker;readEntries(Ljava/io/DataInputStream;)Ljava/util/List;"))
    private List<?> redirectReadEntries(DataInputStream input, Operation<List<?>> original) {
        return ProtocolVersionManager.isBefore(ProtocolVersion.BETA_8) ?
                new ArrayList<>() : original.call(input);
    }

    @WrapOperation(method = "write", at = @At(value = "INVOKE", target =
            "Lnet/minecraft/entity/data/DataTracker;writeAllEntries(Ljava/io/DataOutputStream;)V"))
    private void redirectWriteAllEntries(DataTracker instance, DataOutputStream stream, Operation<Void> original) {
        if (!ProtocolVersionManager.isBefore(ProtocolVersion.BETA_8)) original.call(instance, stream);
    }

    @Inject(method = "size", at = @At("HEAD"), cancellable = true)
    private void size(CallbackInfoReturnable<Integer> cir) {
        if (ProtocolVersionManager.isBefore(ProtocolVersion.BETA_8)) cir.setReturnValue(19);
    }
}
