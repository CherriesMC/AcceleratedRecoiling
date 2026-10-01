package com.wiyuka.acceleratedrecoiling.natives.realtime.compat;

import java.util.Set;
import net.minecraft.tags.TagKey;

/**
 * Immutable cache of a {@code Holder.Reference}'s membership in
 * {@code BlockTags.CLIMBABLE}, keyed by identity of the underlying tag set.
 *
 * <p>This lives in a normal class rather than as a nested type of
 * {@code ClimbableTagMixin}: Mixin relocates nested types of a mixin into the
 * target class under a synthetic name that fails to resolve at runtime
 * ({@code ClassNotFoundException ...$TagMembership$<hash>}).</p>
 */
public final class TagMembership<T> {
    private final Set<TagKey<T>> tags;
    private final boolean member;

    public TagMembership(Set<TagKey<T>> tags, boolean member) {
        this.tags = tags;
        this.member = member;
    }

    public Set<TagKey<T>> tags() {
        return tags;
    }

    public boolean member() {
        return member;
    }
}
