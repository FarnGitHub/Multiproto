package com.github.zr0n1.multiproto;

import com.github.zr0n1.multiproto.parity.optional.TextureParityHelper;
import com.github.zr0n1.multiproto.parity.optional.TranslationParityHelper;
import net.fabricmc.loader.api.FabricLoader;
import net.glasslauncher.mods.gcapi3.api.PreConfigSavedListener;
import net.glasslauncher.mods.gcapi3.impl.GlassYamlFile;
import net.minecraft.client.Minecraft;

public class ConfigSavedListener implements PreConfigSavedListener {
    @Override
    public void onPreConfigSaved(int source, GlassYamlFile oldValues, GlassYamlFile newValues) {
        this.doReload(oldValues, newValues);
    }

    private void doReload(GlassYamlFile oldValues, GlassYamlFile newValues) {
        //noinspection deprecation
        Object inst = FabricLoader.getInstance().getGameInstance();
        if(!(inst instanceof Minecraft mc)) return;
        boolean textureParityA = oldValues.getBoolean("textureParity", true);
        boolean textureParityB = newValues.getBoolean("textureParity", false);
        boolean lightingParityA = oldValues.getBoolean("lightingParity", true);
        boolean lightingParityB = newValues.getBoolean("lightingParity", false);
        boolean translationParityA = oldValues.getBoolean("translationParity", true);
        boolean translationParityB = newValues.getBoolean("translationParity", false);
        if (textureParityA != textureParityB) {
            Multiproto.config.parity.textureParity = textureParityB;
            TextureParityHelper.applyParity();
            if (mc.worldRenderer != null) {
                mc.worldRenderer.reload();
            }
        }
        if (lightingParityA != lightingParityB && mc.isWorldRemote()) {
            Multiproto.config.parity.lightingParity = lightingParityB;
            if (mc.worldRenderer != null) mc.worldRenderer.reload();
        }
        if (translationParityA != translationParityB) {
            Multiproto.config.parity.translationParity = translationParityB;
            TranslationParityHelper.applyParity();
        }
    }
}
