package com.wiyuka.acceleratedrecoiling.mixin;

import ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices;
import com.wiyuka.acceleratedrecoiling.natives.realtime.index.IndexedChunk;
import com.wiyuka.acceleratedrecoiling.natives.realtime.index.RealtimeSection;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Attaches the realtime per-section index to Moonrise's chunk entity storage.
 * Moonrise replaces the vanilla {@code EntitySection}/{@code EntitySectionStorage}
 * classes entirely, so the index is driven from {@link ChunkEntitySlices} instead.
 */
@Mixin(ChunkEntitySlices.class)
public abstract class MoonriseChunkAccess implements IndexedChunk {

    @Final
    @Shadow
    public int minSection;

    @Final
    @Shadow
    public int maxSection;

    @Unique
    private RealtimeSection[] ar$sections;

    @Override
    public RealtimeSection ar$section(int sectionIndex) {
        if (sectionIndex < 0 || sectionIndex > this.maxSection - this.minSection) {
            return null;
        }

        RealtimeSection[] sections = this.ar$sections;
        if (sections == null) {
            sections = new RealtimeSection[this.maxSection - this.minSection + 1];
            this.ar$sections = sections;
        }

        RealtimeSection section = sections[sectionIndex];
        if (section == null) {
            section = new RealtimeSection();
            sections[sectionIndex] = section;
        }

        return section;
    }

    @Inject(method = "addEntity", at = @At("RETURN"))
    private void ar$onAddEntity(Entity entity, int chunkSection, CallbackInfoReturnable<Boolean> cir) {
        if (!cir.getReturnValueZ()) {
            return;
        }

        RealtimeSection section = ar$section(chunkSection - this.minSection);
        if (section != null) {
            section.added(entity);
        }
    }

    @Inject(method = "removeEntity", at = @At("RETURN"))
    private void ar$onRemoveEntity(Entity entity, int chunkSection, CallbackInfoReturnable<Boolean> cir) {
        if (!cir.getReturnValueZ()) {
            return;
        }

        RealtimeSection section = ar$section(chunkSection - this.minSection);
        if (section != null) {
            section.removed(entity);
        }
    }

    @Inject(method = "unload", at = @At("HEAD"))
    private void ar$onUnload(CallbackInfoReturnable<Boolean> cir) {
        RealtimeSection[] sections = this.ar$sections;
        if (sections == null) {
            return;
        }

        for (RealtimeSection section : sections) {
            if (section != null) {
                section.detachAll();
            }
        }
    }
}
