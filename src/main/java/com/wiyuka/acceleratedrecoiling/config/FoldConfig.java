package com.wiyuka.acceleratedrecoiling.config;

/**
 * Runtime configuration for the collision optimization.
 *
 * <p>The values are bridged from the Bukkit {@code config.yml} through system
 * properties. This indirection is required because the plugin main class and
 * the mixin-loaded runtime live in different classloaders and cannot share
 * static fields. The plugin sets the properties in {@code onEnable()}, which
 * runs before any world is ticked, so they are always populated before this
 * class is initialized.</p>
 */
public final class FoldConfig {
    public static final boolean enableEntityCollision =
            Boolean.parseBoolean(System.getProperty("acceleratedrecoiling.enableEntityCollision", "true"));

    public static final boolean fullBoundingBoxLadders =
            Boolean.parseBoolean(System.getProperty("acceleratedrecoiling.fullBoundingBoxLadders", "false"));

    private FoldConfig() {
    }
}
