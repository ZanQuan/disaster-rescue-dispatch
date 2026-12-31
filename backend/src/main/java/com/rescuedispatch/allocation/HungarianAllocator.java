package com.rescuedispatch.allocation;

import java.util.List;

/** TODO (Quân): Nhân bản đội theo slot, thêm hàng/cột giả, chi phí BIG x weight cho cặp không có đường (SRS 9.3). */
public class HungarianAllocator implements AllocationAlgorithm {

    @Override
    public String name() {
        return "HUNGARIAN";
    }

    @Override
    public List<Assignment> allocate(List<TeamSlot> teams, List<RequestItem> requests, double[][] travelSeconds) {
        throw new UnsupportedOperationException("TODO: cài đặt HUNGARIAN");
    }
}
