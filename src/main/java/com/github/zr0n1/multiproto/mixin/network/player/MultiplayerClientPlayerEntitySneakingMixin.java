package com.github.zr0n1.multiproto.mixin.network.player;

import com.github.zr0n1.multiproto.protocol.ProtocolVersion;
import com.github.zr0n1.multiproto.protocol.ProtocolVersionManager;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.Minecraft;
import net.minecraft.client.network.ClientNetworkHandler;
import net.minecraft.client.network.MultiplayerClientPlayerEntity;
import net.minecraft.client.util.Session;
import net.minecraft.entity.player.ClientPlayerEntity;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.play.EntityAnimationPacket;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(MultiplayerClientPlayerEntity.class)
public abstract class MultiplayerClientPlayerEntitySneakingMixin extends ClientPlayerEntity {

    public MultiplayerClientPlayerEntitySneakingMixin(Minecraft minecraft, World world, Session session, int dimensionId) {
        super(minecraft, world, session, dimensionId);
    }

    @WrapOperation(method = "method_1922", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/client/network/ClientNetworkHandler;sendPacket(Lnet/minecraft/network/packet/Packet;)V",
            ordinal = 0))
    private void redirectSendStartSneakingPacket(ClientNetworkHandler handler, Packet packet, Operation<Void> original) {
        if (ProtocolVersionManager.isBefore(ProtocolVersion.BETA_8))
            original.call(handler, new EntityAnimationPacket(this, 104));
        else original.call(handler, packet);
    }

    @WrapOperation(method = "method_1922", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/client/network/ClientNetworkHandler;sendPacket(Lnet/minecraft/network/packet/Packet;)V",
            ordinal = 1))
    private void redirectSendStopSneakingPacket(ClientNetworkHandler handler, Packet packet, Operation<Void> original) {
        if (ProtocolVersionManager.isBefore(ProtocolVersion.BETA_8))
            original.call(handler, new EntityAnimationPacket(this, 105));
        else original.call(handler, packet);
    }
}
