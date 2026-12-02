package com.github.zr0n1.multiproto.uberbukkit.common;

import com.github.zr0n1.multiproto.uberbukkit.common.packet.DiggingOrParticlePacket;
import com.github.zr0n1.multiproto.uberbukkit.common.packet.ServerSoundPacket;
import net.mine_diver.unsafeevents.listener.EventListener;
import net.modificationstation.stationapi.api.event.network.packet.PacketRegisterEvent;

public class UberBukkitPacketListener {

    @SuppressWarnings("unused")
    @EventListener
    public void registerPacket(PacketRegisterEvent event) {
        event.register(62, true, false, ServerSoundPacket.class);
        event.register(63, true, false, DiggingOrParticlePacket.class);
    }
}
