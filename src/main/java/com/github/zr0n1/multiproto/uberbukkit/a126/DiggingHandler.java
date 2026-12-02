package com.github.zr0n1.multiproto.uberbukkit.a126;

import com.github.zr0n1.multiproto.Multiproto;
import com.github.zr0n1.multiproto.uberbukkit.common.packet.DiggingOrParticlePacket;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.Minecraft;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import org.lwjgl.opengl.GL11;

import java.util.ArrayList;
import java.util.HashMap;

public class DiggingHandler {

    public static HashMap<BlockPos, DiggingOrParticlePacket> mpDigging = new HashMap<>();

    public static void render(Minecraft mc) {
        if (!mpDigging.isEmpty()) {
            ArrayList<BlockPos> col = new ArrayList<>(mpDigging.keySet());
            for (BlockPos key : col) {
                DiggingOrParticlePacket packet = mpDigging.get(key);

                if (packet.timestamp + 1000L < System.currentTimeMillis() || mc.world.getBlockId(packet.x, packet.y, packet.z) == 0 || mc.player.getSquaredDistance(packet.x, packet.y, packet.z) > 64D) {
                    mpDigging.remove(key);
                    continue;
                }

                GL11.glDisable(GL11.GL_ALPHA_TEST);
                HitResult mop = new HitResult(packet.x, packet.y, packet.z, packet.face, Vec3d.createCached(packet.x, packet.y, packet.z));
                mc.worldRenderer.renderBlockOutline(mc.player, mop, 0, null, packet.progress);
                GL11.glEnable(GL11.GL_ALPHA_TEST);
            }
        }
    }

    public static void handle(DiggingOrParticlePacket packet) {
        if(!Multiproto.config.uberbukkit.blockBreaking) return;

        @SuppressWarnings("deprecation")
        Minecraft mc = (Minecraft) FabricLoader.getInstance().getGameInstance();
        mc.particleManager.addBlockBreakingParticles(packet.x, packet.y, packet.z, packet.face);

        BlockPos cc = new BlockPos(packet.x, packet.y, packet.z);

        if (DiggingHandler.mpDigging.containsKey(cc)) {
            DiggingHandler.mpDigging.remove(cc, packet);
        }

        if (packet.progress != 0F) {
            DiggingHandler.mpDigging.put(cc, packet);
        }

    }

}
