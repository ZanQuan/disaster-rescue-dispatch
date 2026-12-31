package com.rescuedispatch.allocation;

import java.util.List;

/** TODO (Quân): Như GREEDY nhưng duyệt theo weightFactor giảm dần, cùng mức thì tạo trước xử lý trước (SRS 9.4). */
public class WeightedAllocator implements AllocationAlgorithm {

    @Override
    public String name() {
        return "WEIGHTED";
    }

    @Override
    public List<Assignment> allocate(List<TeamSlot> teams, List<RequestItem> requests, double[][] travelSeconds) {
        throw new UnsupportedOperationException("TODO: cài đặt WEIGHTED");
    }
}
