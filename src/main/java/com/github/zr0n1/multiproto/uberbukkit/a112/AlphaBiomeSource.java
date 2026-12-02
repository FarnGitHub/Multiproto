package com.github.zr0n1.multiproto.uberbukkit.a112;

import net.minecraft.world.biome.source.FixedBiomeSource;

public class AlphaBiomeSource extends FixedBiomeSource {
    public static final AlphaBiome ALPHA_BIOME = new AlphaBiome();

    public AlphaBiomeSource() {
        super(ALPHA_BIOME, 1.0, 0.5);
    }
}
