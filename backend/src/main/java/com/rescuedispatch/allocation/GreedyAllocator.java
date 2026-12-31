package com.rescuedispatch.allocation;

import java.util.List;

/** TODO (Quân): Duyệt yêu cầu theo thời điểm tạo, gán slot có thời gian nhỏ nhất, không xét khẩn cấp (SRS 9.4). */
public class GreedyAllocator implements AllocationAlgorithm {

    @Override
    public String name() {
        return "GREEDY";
    }

    @Override
    public List<Assignment> allocate(List<TeamSlot> teams, List<RequestItem> requests, double[][] travelSeconds) {
        throw new UnsupportedOperationException("TODO: cài đặt GREEDY");
    }
}
