package com.github.zr0n1.multiproto.mixin.parity.entity;

import com.github.zr0n1.multiproto.protocol.ProtocolVersion;
import com.github.zr0n1.multiproto.protocol.ProtocolVersionManager;
import net.minecraft.block.Block;
import net.minecraft.client.Minecraft;
import net.minecraft.client.network.MultiplayerClientPlayerEntity;
import net.minecraft.client.util.Session;
import net.minecraft.entity.player.ClientPlayerEntity;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(MultiplayerClientPlayerEntity.class)
public abstract class PlayerEntityOnLadderMixin extends ClientPlayerEntity {

    public PlayerEntityOnLadderMixin(Minecraft minecraft, World world, Session session, int dimensionId) {
        super(minecraft, world, session, dimensionId);
    }

    @Override
    public boolean isOnLadder() {
        boolean result = super.isOnLadder();
        if(ProtocolVersionManager.isBeforeOrBukkitClient(ProtocolVersion.BETA_11)) {
            MultiplayerClientPlayerEntity player = (MultiplayerClientPlayerEntity)(Object)this;
            int x = MathHelper.floor(player.x);
            int y = MathHelper.floor(player.boundingBox.minY);
            int z = MathHelper.floor(player.z);
            return result || player.world.getBlockId(x, y + 1, z) == Block.LADDER.id;
        }
        return result;
    }

}
