package com.wiyuka.accrecoiling;

import org.bukkit.plugin.java.JavaPlugin;

/**
 * AcceleratedRecoiling - AABB entity collision optimization for LeavesMC.
 *
 * <p>This class is intentionally a thin shell, and it lives in its own package
 * <b>outside</b> the mixin {@code package-name} ({@code com.wiyuka.acceleratedrecoiling}).
 * Leavesclip extracts every class under the mixin package into a separate mixin
 * jar that is added to the server classloader, which is the <em>parent</em> of
 * Paper's plugin classloader. Paper's plugin classloader is parent-first, so if
 * this class were inside the mixin package the mixin-jar copy would win and
 * {@link JavaPlugin} would reject it
 * ("JavaPlugin requires to be created by a valid classloader"). Keeping it in a
 * sibling package guarantees the plugin classloader loads it.</p>
 *
 * <p>The real work lives in the mixin and runtime classes, which are loaded by
 * the Leavesclip classloader. Because that classloader cannot see classes loaded
 * by the Bukkit plugin classloader, the two sides must not share static state.
 * Config values are therefore published through system properties here and read
 * back by {@code com.wiyuka.acceleratedrecoiling.config.FoldConfig}.</p>
 */
public final class AcceleratedRecoiling extends JavaPlugin {
    public static final String MODID = "acceleratedrecoiling";

    @Override
    public void onEnable() {
        saveDefaultConfig();
        boolean enableEntityCollision = getConfig().getBoolean("enable-entity-collision", true);
        boolean fullBoundingBoxLadders = getConfig().getBoolean("full-bounding-box-ladders", false);

        System.setProperty("acceleratedrecoiling.enableEntityCollision",
                Boolean.toString(enableEntityCollision));
        System.setProperty("acceleratedrecoiling.fullBoundingBoxLadders",
                Boolean.toString(fullBoundingBoxLadders));

        getLogger().info("Enabled (entity-collision=" + enableEntityCollision
                + ", full-bounding-box-ladders=" + fullBoundingBoxLadders + ")");
    }
}
