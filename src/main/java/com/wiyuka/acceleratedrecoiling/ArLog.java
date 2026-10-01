package com.wiyuka.acceleratedrecoiling;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Logger used by the runtime classes that are loaded by the Leavesclip mixin
 * classloader. It is deliberately independent of the plugin main class so the
 * runtime never has to load the {@code JavaPlugin} subclass.
 */
public final class ArLog {
    public static final Logger LOGGER = LoggerFactory.getLogger("AcceleratedRecoiling");

    private ArLog() {
    }
}
