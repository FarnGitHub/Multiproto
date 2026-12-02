package com.github.zr0n1.multiproto.uberbukkit.common.packet;

import com.github.zr0n1.multiproto.Multiproto;
import net.minecraft.network.NetworkHandler;
import net.minecraft.network.packet.Packet;
import net.modificationstation.stationapi.api.entity.player.PlayerHelper;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;

public class ServerSoundPacket extends Packet {
	public String sound;
	public double x;
	public double y;
	public double z;
	public float volume;
	public float pitch;

	public void read(DataInputStream stream) {
		try {
			this.sound = stream.readUTF();
			this.x = stream.readDouble();
			this.y = stream.readDouble();
			this.z = stream.readDouble();
			this.volume = stream.readFloat();
			this.pitch = stream.readFloat();
		} catch (IOException e) {
			throw new RuntimeException(e);
		}
	}

	public void write(DataOutputStream stream) {
	}

	public void apply(NetworkHandler stream) {
		if(Multiproto.config.uberbukkit.play62Sound)
			PlayerHelper.getPlayerFromGame().world.playSound(x, y, z, sound, volume, pitch);
	}

	public int size() {
		return this.sound.length() + 24 + 8;
	}
}
