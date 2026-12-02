package com.github.zr0n1.multiproto;
import net.glasslauncher.mods.gcapi3.api.ConfigCategory;
import net.glasslauncher.mods.gcapi3.api.ConfigEntry;

public class Config {

    @ConfigCategory(name = "Parity")
    public ParityConfig parity = new ParityConfig();

    public static class ParityConfig {
        @ConfigEntry(name = "Version name parity", description = "Shows version name on HUD < Beta 1.6")
        public Boolean showVersion = true;

        @ConfigEntry(name = "Texture parity", description = "Changes textures to match version")
        public Boolean textureParity = true;

        @ConfigEntry(name = "Lighting parity", description = "Toggles smooth lighting to match version")
        public Boolean lightingParity = true;

        @ConfigEntry(name = "Name rendering parity", description = "enders player names larger < Beta 1.3")
        public Boolean nameRenderParity = true;

        @ConfigEntry(name = "Tooltip name parity", description = "Changes tooltip names to match version")
        public Boolean translationParity = true;
    }

    @ConfigEntry(name="show protocol", description = "Show Version Protocol in F3 Debug Screen")
    public Boolean showProtocol = true;

    @ConfigEntry(name="Protocol Y position", description = "Y Position of Protocol Text in F3 Debug Screen")
    public Integer protocolYPos = 116;

    @ConfigEntry(name = "Custom version name", description = "Shows custom version name on HUD")
    public String customVersionName = "";

    @ConfigEntry(name = "Server side sound (UberBukkit Only)", description = "Make client play sound based on what server say")
    public Boolean play62Sound = false;

    @ConfigEntry(name = "Server side block breaking (UberBukkit a1.2.6 Only)", description = "Visible Block breaking from other player")
    public Boolean blockBreaking = false;
}
