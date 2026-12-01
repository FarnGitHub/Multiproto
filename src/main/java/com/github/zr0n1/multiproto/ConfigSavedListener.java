package com.github.zr0n1.multiproto;

import com.github.zr0n1.multiproto.parity.optional.TextureParityHelper;
import com.github.zr0n1.multiproto.parity.optional.TranslationParityHelper;
import farn.multiproto.biome.AlphaBiome;
import farn.multiproto.biome.AlphaBiomeSource;
import farn.multiproto.biome.ChosenBiomeColor;
import net.fabricmc.api.EnvType;
import net.fabricmc.loader.api.FabricLoader;
import net.glasslauncher.mods.gcapi3.api.PreConfigSavedListener;
import net.glasslauncher.mods.gcapi3.impl.EventStorage;
import net.glasslauncher.mods.gcapi3.impl.GlassYamlFile;
import net.minecraft.client.Minecraft;

import java.io.IOException;

public class ConfigSavedListener implements PreConfigSavedListener {
    @Override
    public void onPreConfigSaved(int source, GlassYamlFile oldValues, GlassYamlFile newValues) {
        this.doReload(oldValues, newValues);
    }

    private void doReload(GlassYamlFile oldValues, GlassYamlFile newValues) {
        //noinspection deprecation
        Minecraft mc = (Minecraft) FabricLoader.getInstance().getGameInstance();
        boolean textureParityA = oldValues.getBoolean("textureParity", true);
        boolean textureParityB = newValues.getBoolean("textureParity", false);
        boolean lightingParityA = oldValues.getBoolean("lightingParity", true);
        boolean lightingParityB = newValues.getBoolean("lightingParity", false);
        boolean translationParityA = oldValues.getBoolean("translationParity", true);
        boolean translationParityB = newValues.getBoolean("translationParity", false);
        if (textureParityA != textureParityB) {
            Multiproto.config.textureParity = textureParityB;
            TextureParityHelper.applyParity();
            if (mc.worldRenderer != null) {
                mc.worldRenderer.reload();
            }
        }
        if (lightingParityA != lightingParityB && mc.isWorldRemote()) {
            Multiproto.config.lightingParity = lightingParityB;
            if (mc.worldRenderer != null) mc.worldRenderer.reload();
        }
        if (translationParityA != translationParityB) {
            Multiproto.config.translationParity = translationParityB;
            TranslationParityHelper.applyParity();
        }
    }
}
