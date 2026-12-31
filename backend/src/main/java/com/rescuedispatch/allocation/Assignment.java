package com.rescuedispatch.allocation;

/** Một cặp được gán: cost = travelSeconds * weightFactor (SRS mục 9.3). */
public record Assignment(long teamId, long requestId, double travelSeconds, double cost) {
}
