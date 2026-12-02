package com.github.zr0n1.multiproto.mixin.uberbukkit.a126;

import com.github.zr0n1.multiproto.uberbukkit.a126.DiggingHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.client.render.GameRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GameRenderer.class)
public class GameRendererMixin {

    @Shadow
    private Minecraft client;

    @Inject(method="renderFrame", at = @At(value = "INVOKE", target = "Lorg/lwjgl/opengl/GL11;glBlendFunc(II)V", shift = At.Shift.BEFORE))
    public void multiproto_renderMpBlockBreak(CallbackInfo ci) {
        DiggingHandler.render(this.client);
    }
}
