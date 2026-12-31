package com.rescuedispatch.allocation;

import java.util.List;

public interface AllocationAlgorithm {

    /** GREEDY, WEIGHTED hoặc HUNGARIAN. */
    String name();

    /**
     * @param teams         các đội còn slot (đã bỏ đội có k = 0)
     * @param requests      các yêu cầu cần phân bổ
     * @param travelSeconds ma trận thời gian di chuyển: hàng = đội (theo thứ tự teams),
     *                      cột = yêu cầu (theo thứ tự requests); Double.POSITIVE_INFINITY nghĩa là không có đường đi
     * @return các cặp được gán; yêu cầu không có trong kết quả là chưa được gán
     */
    List<Assignment> allocate(List<TeamSlot> teams, List<RequestItem> requests, double[][] travelSeconds);
}
