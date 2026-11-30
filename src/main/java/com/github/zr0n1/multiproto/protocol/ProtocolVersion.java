package com.github.zr0n1.multiproto.protocol;

import org.jetbrains.annotations.NotNull;

import java.util.SortedSet;
import java.util.TreeSet;

/**
 * Represents a Minecraft multiplayer protocol version.
 *
 * @param version     Protocol version number.
 *                    (Example: {@code 14} for Beta 1.7 - Beta 1.7.3.)
 * @param type        Version type.
 * @param firstClient First client version number.
 * @param lastClient  Last client version number.
 */
@SuppressWarnings("unused")
public record ProtocolVersion(int version, Type type, String firstClient, String lastClient) implements Comparable<ProtocolVersion> {

    public static final SortedSet<ProtocolVersion> PROTOCOL_VERSIONS = new TreeSet<>();
    public static final SortedSet<ProtocolVersion> UBER_BUKKIT_PROTOCOL_VERSIONS = new TreeSet<>();
    public static final SortedSet<ProtocolVersion> BETA_PROTOCOL_VERSIONS = new TreeSet<>();

    /**
     * UberBukkit a1.2.6
     */
    public static final ProtocolVersion UB_A126 = new ProtocolVersion(2000, Type.UB_CLIENT, "1.2.6");
    /**
     * UberBukkit a1.1.2_01
     */
    public static final ProtocolVersion UB_A112 = new ProtocolVersion(1984, Type.UB_CLIENT, "1.1.2_01");
    /**
     * Beta 1.7 - Beta 1.7.3
     */
    public static final ProtocolVersion BETA_14 = new ProtocolVersion(14, Type.BETA, "1.7", "1.7.3");
    /**
     * Beta 1.6 - Beta 1.6.6
     */
    public static final ProtocolVersion BETA_13 = new ProtocolVersion(13, Type.BETA, "1.6", "1.6.6");

    /**
     * Beta 1.5 - Beta 1.5_01
     */
    public static final ProtocolVersion BETA_11 = new ProtocolVersion(11, Type.BETA, "1.5", "1.5_01");

    /**
     * Beta 1.4 - Beta 1.4_01
     */
    public static final ProtocolVersion BETA_10 = new ProtocolVersion(10, Type.BETA, "1.4", "1.4_01");

    /**
     * Beta 1.3 - Beta 1.3_01
     */
    public static final ProtocolVersion BETA_9 = new ProtocolVersion(9, Type.BETA, "1.3", "1.3_01");

    /**
     * Beta 1.2 - Beta 1.2_02
     */
    public static final ProtocolVersion BETA_8 = new ProtocolVersion(8, Type.BETA, "1.2", "1.2_02");

    /**
     * Beta 1.1_02
     */
    public static final ProtocolVersion BETA_INITIAL_8 = new ProtocolVersion(8, Type.BETA_INITIAL, "1.1_02");

    /**
     * Beta 1.0 - Beta 1.1_01
     */
    public static final ProtocolVersion BETA_INITIAL_7 = new ProtocolVersion(7, Type.BETA_INITIAL, "1.0", "1.1_01");

    /**
     * @param version {@link #version}
     * @param type    {@link #type}
     * @param client  {@link #firstClient} {@link #lastClient}
     */

    public ProtocolVersion(int version, Type type, String client) {
        this(version, type, client, client);
    }

    public ProtocolVersion(int version, Type type, String firstClient, String lastClient) {
        this.version = version;
        this.type = type;
        this.firstClient = firstClient;
        this.lastClient = lastClient;
        PROTOCOL_VERSIONS.add(this);
        if (type == Type.UB_CLIENT) UBER_BUKKIT_PROTOCOL_VERSIONS.add(this);
        else BETA_PROTOCOL_VERSIONS.add(this);
    }

    /**
     * @param s {@link String} representing a protocol versions's type and version number.
     * @return {@link ProtocolVersion} which matches the given string or {@link #BETA_14}.
     * @see #toString()
     */
    public static ProtocolVersion fromString(String s) {
        if (s == null || s.isBlank()) return BETA_14;
        String s1 = s.replaceAll("\\s", "");
        return PROTOCOL_VERSIONS.stream().filter(p -> p.toString().equalsIgnoreCase(s1)).findFirst().orElse(BETA_14);
    }

    public String nameRange(boolean abbreviate) {
        return (firstClient.equals(lastClient) ? name(firstClient, abbreviate) :
                String.join((abbreviate ? "-" : " - "), name(firstClient, abbreviate), name(lastClient, abbreviate)));
    }

    public String name(boolean abbreviate) {
        return name(lastClient, abbreviate);
    }

    private String name(String s, boolean abbreviate) {
        if (isBukkitClient()) {
            return (abbreviate ? "UB a" : "UberBukkit-Client Alpha v") + s;
        }
        return (abbreviate ? type.shortLabel : type.label) + (abbreviate ? "" : " ") + s;
    }

    public String versionName() {
        if (isBukkitClient()) {
            return "Alpha " + lastClient;
        }
        return name(lastClient, false);
    }

    /**
     * @return {@link String} representing the {@link ProtocolVersion} by {@link #type} and {@link #version}.<br>
     * (Example: {@link #BETA_14} -> {@code "beta_14"})
     */
    @Override
    public @NotNull String toString() {
        return String.join("_", type.toString(), String.valueOf(version)).toLowerCase();
    }

    public boolean isBefore(ProtocolVersion target) {
        return this.compareTo(target) < 0;
    }

    /**
     * Compares release order via type and version number.
     */
    @Override
    public int compareTo(ProtocolVersion version) {
        if (this.type != version.type) return this.type.compareTo(version.type);
        return Integer.compare(this.version, version.version);
    }

    public boolean isBukkitClient() {
        return this.type == Type.UB_CLIENT;
    }

    /**
     * Enum representing protocol version type.
     */
    public enum Type {
        /**
         * Beta 1.0 - Beta 1.1_02.
         */
        BETA_INITIAL("Beta", "b"),
        /**
         * Beta 1.2 - Beta 1.7.3.
         */
        BETA("Beta", "b"),
        /**
         * UberBukkit Client
         */
        UB_CLIENT("UberBukkit Client", "ub");

        public final String label;
        public final String shortLabel;
        public final int majorVersion;

        Type(String label, String shortLabel) {
            this.label = label;
            this.shortLabel = shortLabel;
            this.majorVersion = 1;
        }
    }
}


