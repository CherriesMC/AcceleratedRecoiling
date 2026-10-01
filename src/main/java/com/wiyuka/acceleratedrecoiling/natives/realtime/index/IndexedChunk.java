package com.wiyuka.acceleratedrecoiling.natives.realtime.index;

/**
 * Implemented (via mixin) by Moonrise's {@code ChunkEntitySlices}. Holds one
 * {@link RealtimeSection} per 16^3 section of the chunk column.
 */
public interface IndexedChunk {

    /**
     * @param sectionIndex {@code sectionY - minSection}
     * @return the section index for the given index, or {@code null} if out of range
     */
    RealtimeSection ar$section(int sectionIndex);
}
