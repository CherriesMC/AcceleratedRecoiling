package com.wiyuka.acceleratedrecoiling.mixin;

import ca.spottedleaf.moonrise.patches.chunk_system.level.entity.ChunkEntitySlices;
import ca.spottedleaf.moonrise.patches.chunk_system.level.entity.EntityLookup;
import com.wiyuka.acceleratedrecoiling.natives.realtime.index.IndexedChunk;
import com.wiyuka.acceleratedrecoiling.natives.realtime.index.IndexedLookup;
import com.wiyuka.acceleratedrecoiling.natives.realtime.index.RealtimeSection;
import net.minecraft.server.level.FullChunkStatus;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.AABB;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

/**
 * Exposes the realtime per-section index over Moonrise's entity lookup, mirroring
 * the vanilla {@code EntitySectionStorage.forEachAccessibleNonEmptySection} contract.
 */
@Mixin(EntityLookup.class)
public abstract class MoonriseLookupAccess implements IndexedLookup {

    @Shadow
    public abstract ChunkEntitySlices getChunk(int chunkX, int chunkZ);

    @Override
    public boolean ar$forEachSection(AABB box, SectionVisitor visitor) {
        int minChunkX = (Mth.floor(box.minX) - 2) >> 4;
        int maxChunkX = (Mth.floor(box.maxX) + 2) >> 4;
        int minChunkZ = (Mth.floor(box.minZ) - 2) >> 4;
        int maxChunkZ = (Mth.floor(box.maxZ) + 2) >> 4;

        for (int chunkZ = minChunkZ; chunkZ <= maxChunkZ; chunkZ++) {
            for (int chunkX = minChunkX; chunkX <= maxChunkX; chunkX++) {
                ChunkEntitySlices chunk = this.getChunk(chunkX, chunkZ);
                if (chunk == null || !chunk.status.isOrAfter(FullChunkStatus.FULL)) {
                    continue;
                }

                int minSection = Math.max(chunk.minSection, Mth.floor(box.minY - 2.0) >> 4);
                int maxSection = Math.min(chunk.maxSection, Mth.floor(box.maxY + 2.0) >> 4);
                IndexedChunk indexed = (IndexedChunk) (Object) chunk;

                for (int sectionY = minSection; sectionY <= maxSection; sectionY++) {
                    RealtimeSection section = indexed.ar$section(sectionY - chunk.minSection);
                    if (section == null || section.isEmpty()) {
                        continue;
                    }

                    if (!visitor.visit(section)) {
                        return false;
                    }
                }
            }
        }

        return true;
    }
}
