package com.wiyuka.acceleratedrecoiling.natives.realtime.index;

import net.minecraft.world.phys.AABB;

/**
 * Implemented (via mixin) by Moonrise's {@code EntityLookup}. Leaves replaces the
 * vanilla entity section storage with Moonrise's chunk-system entity lookup, so the
 * realtime index has to be driven from there instead of
 * {@code LevelEntityGetterAdapter}/{@code EntitySection}.
 */
public interface IndexedLookup {

    /**
     * Visits every non-empty realtime section overlapping {@code box}.
     *
     * @return {@code false} if the visitor aborted the iteration, {@code true} otherwise
     */
    boolean ar$forEachSection(AABB box, SectionVisitor visitor);

    @FunctionalInterface
    interface SectionVisitor {
        /**
         * @return {@code false} to abort iteration, {@code true} to continue
         */
        boolean visit(RealtimeSection section);
    }
}
