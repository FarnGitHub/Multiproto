package com.github.zr0n1.multiproto.uberbukkit.common.packet;

import com.github.zr0n1.multiproto.protocol.ProtocolVersionManager;
import com.github.zr0n1.multiproto.uberbukkit.a126.DiggingHandler;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.Minecraft;
import net.minecraft.network.NetworkHandler;
import net.minecraft.network.packet.Packet;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;

public class DiggingOrParticlePacket extends Packet {
	public int x;
	public int y;
	public int z;
	public int face;
	public float progress;
	public long timestamp;

	public String type;
	public float velocityX;
	public float velocityY;
	public float velocityZ;
	public float velocityScale;
	public int count;

	public void read(DataInputStream stream) {
        try {
            this.readImpl(stream);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

	private void readImpl(DataInputStream stream) throws IOException {
		if(ProtocolVersionManager.isA112()) {
			this.type = readString(stream, 64);
			this.x = Float.floatToIntBits(stream.readFloat());
			this.y = Float.floatToIntBits(stream.readFloat());
			this.z = Float.floatToIntBits(stream.readFloat());
			this.velocityX = stream.readFloat();
			this.velocityY = stream.readFloat();
			this.velocityZ = stream.readFloat();
			this.velocityScale = stream.readFloat();
			this.count = stream.readInt();
		} else {
			this.x = stream.readInt();
			this.y = stream.readInt();
			this.z = stream.readInt();
			this.face = stream.readByte();
			this.progress = stream.readFloat();
			this.timestamp = System.currentTimeMillis();
		}
	}

	public void write(DataOutputStream var1) {
	}

	public void apply(NetworkHandler var1) {
		if(ProtocolVersionManager.isA112()) {
			float x = Float.intBitsToFloat(this.x);
			float y = Float.intBitsToFloat(this.y);
			float z = Float.intBitsToFloat(this.z);
			@SuppressWarnings("deprecation")
			Minecraft mc = (Minecraft) FabricLoader.getInstance().getGameInstance();
			for (int i = 0; i < this.count; i++) {
				double d = mc.world.random.nextGaussian() * this.velocityX;
				double e = mc.world.random.nextGaussian() * this.velocityY;
				double f = mc.world.random.nextGaussian() * this.velocityZ;
				double g = mc.world.random.nextGaussian() * this.velocityScale;
				double h = mc.world.random.nextGaussian() * this.velocityScale;
				double j = mc.world.random.nextGaussian() * this.velocityScale;
				mc.worldRenderer.addParticle(this.type, x + d, y + e, z + f, g, h, j);
			}
		} else {
			DiggingHandler.handle(this);
		}
	}

	public int size() {
		return ProtocolVersionManager.isA112() ? type.length() + 36 : 17;
	}
}
