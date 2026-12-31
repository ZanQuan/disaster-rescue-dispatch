package com.rescuedispatch.allocation;

/** Một đội còn freeSlots suất nhiệm vụ trống (k = capacity - nhiệm vụ chưa xong, SRS YC-6.1). */
public record TeamSlot(long teamId, int freeSlots) {
}
