package com.github.zr0n1.multiproto.parity.optional;

import com.github.zr0n1.multiproto.Multiproto;
import com.github.zr0n1.multiproto.protocol.ProtocolVersion;
import com.github.zr0n1.multiproto.protocol.ProtocolVersionManager;
import net.mine_diver.unsafeevents.listener.EventListener;
import net.minecraft.block.Block;
import net.modificationstation.stationapi.api.client.event.texture.TextureRegisterEvent;
import net.modificationstation.stationapi.api.client.texture.atlas.Atlases;
import net.modificationstation.stationapi.api.client.texture.atlas.ExpandableAtlas;

public class TextureParityHelper {

    /**
     * smooth stone, sandstone, planks, cobblestone
     */
    private static final int[] slabSideTextures = new int[4];
    /**
     * cross off, cross on
     */
    private static final int[] redstoneWireTextures = new int[2];
    /**
     * a1.1.2_01 side and bottom texture ore storage block
     */
    public static int[] storageTexture = new int[6];

    @SuppressWarnings("unused")
    @EventListener
    public void registerTextures(TextureRegisterEvent event) {
        applyParity();
    }

    public static void applyParity() {
        ExpandableAtlas terrain = Atlases.getTerrain();
        if (Multiproto.config.parity.textureParity && ProtocolVersionManager.isBeforeOrBukkitClient(ProtocolVersion.BETA_14)) {
            Block.BRICKS.textureId = terrain.addTexture(Multiproto.NAMESPACE.id("block/bricks")).index;
            Block.COBBLESTONE.textureId = terrain.addTexture(Multiproto.NAMESPACE.id("block/cobblestone")).index;
            slabSideTextures[0] = terrain.addTexture(Multiproto.NAMESPACE.id("block/smooth_stone_slab_side")).index;
            slabSideTextures[1] = terrain.addTexture(Multiproto.NAMESPACE.id("block/sandstone_slab_side")).index;
            slabSideTextures[2] = terrain.addTexture(Multiproto.NAMESPACE.id("block/planks_slab_side")).index;
            slabSideTextures[3] = terrain.addTexture(Multiproto.NAMESPACE.id("block/cobblestone_slab_side")).index;
        } else {
            Block.BRICKS.textureId = 7;
            Block.COBBLESTONE.textureId = 16;
        }
        if (Multiproto.config.parity.textureParity && ProtocolVersionManager.isBeforeOrBukkitClient(ProtocolVersion.BETA_9)) {
            Block.REDSTONE_WIRE.textureId = redstoneWireTextures[0] = terrain.addTexture(Multiproto.NAMESPACE.id("block/redstone_dust_cross")).index;
            terrain.addTexture(Multiproto.NAMESPACE.id("block/redstone_dust_line"));
            redstoneWireTextures[1] = terrain.addTexture(Multiproto.NAMESPACE.id("block/redstone_dust_cross_on")).index;
            terrain.addTexture(Multiproto.NAMESPACE.id("block/redstone_dust_line_on"));
        } else {
            Block.REDSTONE_WIRE.textureId = 164;
        }
        if(Multiproto.config.parity.textureParity && ProtocolVersionManager.isA112()){
            storageTexture[0] = terrain.addTexture(Multiproto.NAMESPACE.id("block/storage/steelBottom")).index;
            storageTexture[1] = terrain.addTexture(Multiproto.NAMESPACE.id("block/storage/steelSide")).index;
            storageTexture[2] = terrain.addTexture(Multiproto.NAMESPACE.id("block/storage/goldBottom")).index;
            storageTexture[3] = terrain.addTexture(Multiproto.NAMESPACE.id("block/storage/goldSide")).index;
            storageTexture[4] = terrain.addTexture(Multiproto.NAMESPACE.id("block/storage/diamondBottom")).index;
            storageTexture[5] = terrain.addTexture(Multiproto.NAMESPACE.id("block/storage/diamondSide")).index;
        }
        Multiproto.LOGGER.info("Registered version parity textures");
    }

    public static int getSlabTexture(int meta) {
        return slabSideTextures[meta % slabSideTextures.length];
    }

    public static int getRedstoneWireTexture(int meta) {
        return redstoneWireTextures[meta % redstoneWireTextures.length];
    }
}
