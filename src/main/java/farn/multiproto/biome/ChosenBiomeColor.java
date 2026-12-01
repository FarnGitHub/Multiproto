package farn.multiproto.biome;

import com.github.zr0n1.multiproto.Multiproto;
import net.minecraft.world.biome.source.BiomeSource;
import net.modificationstation.stationapi.api.worldgen.biome.BiomeColorProvider;

import java.util.function.IntSupplier;

public class ChosenBiomeColor implements BiomeColorProvider {
    private final int alphaColor;
    private final IntSupplier delegate;

    public ChosenBiomeColor(int alphaColor, IntSupplier delegate) {
        this.alphaColor = alphaColor;
        this.delegate = delegate;
    }
    @Override
    public int getColor(BiomeSource source, int x, int z) {
        return Multiproto.config.textureParity ? alphaColor : delegate.getAsInt();
    }
}
