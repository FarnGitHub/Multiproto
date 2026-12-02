package com.github.zr0n1.multiproto.uberbukkit.a112;

import com.github.zr0n1.multiproto.Multiproto;
import net.minecraft.client.color.world.FoliageColors;
import net.minecraft.client.color.world.GrassColors;
import net.minecraft.world.biome.Biome;

public class AlphaBiome extends Biome {
    public static final int ALPHA_FOLIAGE_COLOR = 5242667;
    public static final int ALPHA_GRASS_COLOR = 11272039;
    public static final int ALPHA_SKY_COLOR = 8961023;

    public AlphaBiome() {
        this.setLeavesColor((source, x, z) ->
                Multiproto.config.parity.textureParity ?
                        ALPHA_FOLIAGE_COLOR :
                        FoliageColors.getColor(1.0, 0.5)

        );
        this.setGrassColorProvider((source, x, z) ->
                Multiproto.config.parity.textureParity ?
                        ALPHA_GRASS_COLOR :
                        GrassColors.getColor(1.0, 0.5)
        );
        this.setName("Alpha");
    }

    @Override
    public int getSkyColor(float temperature) {
        return ALPHA_SKY_COLOR;
    }
}
