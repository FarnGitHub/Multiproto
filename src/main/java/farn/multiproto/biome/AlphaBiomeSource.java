package farn.multiproto.biome;

import net.minecraft.world.biome.source.FixedBiomeSource;

public class AlphaBiomeSource extends FixedBiomeSource {
    public static final AlphaBiome ALPHA_BIOME = new AlphaBiome();

    public AlphaBiomeSource() {
        super(ALPHA_BIOME, 1.0, 0.5);
    }
}
