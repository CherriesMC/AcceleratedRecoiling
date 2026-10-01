package com.wiyuka.acceleratedrecoiling.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.wiyuka.acceleratedrecoiling.natives.realtime.BatchedCollisions;
import com.wiyuka.acceleratedrecoiling.natives.realtime.RealtimeNative;
import java.util.List;
import java.util.function.Predicate;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(Entity.class)
abstract class BatchedMovementMixin {
    /**
     * LeavesMC runs on Paper/Moonrise, whose {@code Entity.collide} no longer calls
     * {@code Level.getEntityCollisions}; instead it gathers hard entity collisions via
     * {@code CollisionUtil.getEntityHardCollisions}. When the native index proves the
     * area contains no entity obstacles we skip that gather entirely (the caller
     * ignores the boolean result and reuses the same list as the step-collision list).
     */
    @WrapOperation(
            method = "collide",
            at = @At(
                    value = "INVOKE",
                    target = "Lca/spottedleaf/moonrise/patches/collisions/CollisionUtil;"
                            + "getEntityHardCollisions(Lnet/minecraft/world/level/Level;"
                            + "Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/phys/AABB;"
                            + "Ljava/util/List;ILjava/util/function/Predicate;)Z"))
    private boolean ar$hardCollisions(Level level, Entity entity, AABB area, List<AABB> into,
            int collisionFlags, Predicate<Entity> predicate, Operation<Boolean> original) {
        if (RealtimeNative.isEnabled() && BatchedCollisions.noEntityObstacles(entity, area)) {
            return false;
        }
        return original.call(level, entity, area, into, collisionFlags, predicate);
    }
}
