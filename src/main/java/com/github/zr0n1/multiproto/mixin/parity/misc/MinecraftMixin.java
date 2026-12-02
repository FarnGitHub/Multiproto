package com.github.zr0n1.multiproto.mixin.parity.misc;

import com.github.zr0n1.multiproto.Multiproto;
import com.github.zr0n1.multiproto.protocol.ProtocolVersion;
import com.github.zr0n1.multiproto.protocol.ProtocolVersionManager;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.Minecraft;
import net.minecraft.client.option.GameOptions;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Slice;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Minecraft.class)
public class MinecraftMixin {

    @WrapMethod(method = "isAmbientOcclusionEnabled")
    private static boolean applyLightingParity(Operation<Boolean> original) {
        return !(Multiproto.config.parity.lightingParity && ProtocolVersionManager.isBeforeOrBukkitClient(ProtocolVersion.BETA_9)) && original.call();
    }

    @Inject(method = "startGame", at = @At("HEAD"))
    private void joinSinglePlayerWorld(CallbackInfo ci) {
        ProtocolVersionManager.setVersion(ProtocolVersion.BETA_14);
    }

    @WrapOperation(method = "run", at = @At(value = "FIELD", target = "Lnet/minecraft/client/option/GameOptions;fancyGraphics:Z"),
            slice = @Slice(from = @At(value = "INVOKE", target = "Lnet/minecraft/client/Minecraft;logGlError(Ljava/lang/String;)V")))
    private boolean applyFancyGrassParity(GameOptions instance, Operation<Boolean> original) {
        return !(Multiproto.config.parity.textureParity && (ProtocolVersionManager.isBeforeOrBukkitClient(ProtocolVersion.BETA_11))) &&
                original.call(instance);
    }
}
