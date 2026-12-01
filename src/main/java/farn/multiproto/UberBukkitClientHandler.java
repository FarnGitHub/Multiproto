package farn.multiproto;

import com.github.zr0n1.multiproto.Multiproto;
import farn.multiproto.packet.Packet63Packet;
import farn.multiproto.packet.ServerSoundPacket;
import net.mine_diver.unsafeevents.listener.EventListener;
import net.modificationstation.stationapi.api.client.event.texture.TextureRegisterEvent;
import net.modificationstation.stationapi.api.client.texture.atlas.Atlases;
import net.modificationstation.stationapi.api.client.texture.atlas.ExpandableAtlas;
import net.modificationstation.stationapi.api.event.network.packet.PacketRegisterEvent;

@SuppressWarnings("unused")
public class UberBukkitClientHandler {

    public static int[] storageTexture = new int[6];

    @EventListener
    public void registerPacket(PacketRegisterEvent event) {
        event.register(62, true, false, ServerSoundPacket.class);
        event.register(63, true, false, Packet63Packet.class);
    }

    @EventListener
    public void registerTextures(TextureRegisterEvent event) {
        ExpandableAtlas terrain = Atlases.getTerrain();
        storageTexture[0] = terrain.addTexture(Multiproto.NAMESPACE.id("block/storage/steelBottom")).index;
        storageTexture[1] = terrain.addTexture(Multiproto.NAMESPACE.id("block/storage/steelSide")).index;
        storageTexture[2] = terrain.addTexture(Multiproto.NAMESPACE.id("block/storage/goldBottom")).index;
        storageTexture[3] = terrain.addTexture(Multiproto.NAMESPACE.id("block/storage/goldSide")).index;
        storageTexture[4] = terrain.addTexture(Multiproto.NAMESPACE.id("block/storage/diamondBottom")).index;
        storageTexture[5] = terrain.addTexture(Multiproto.NAMESPACE.id("block/storage/diamondSide")).index;
    }
}
