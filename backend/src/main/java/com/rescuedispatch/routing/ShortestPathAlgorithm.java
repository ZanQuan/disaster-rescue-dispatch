package com.rescuedispatch.routing;

public interface ShortestPathAlgorithm {

    /** Tên thuật toán dùng ở tham số algo của API: DIJKSTRA hoặc ASTAR. */
    String name();

    /**
     * Tìm đường ngắn nhất theo thời gian di chuyển giữa hai đỉnh đồ thị.
     * Trả về null nếu không có đường đi (do bị chặn cô lập).
     */
    PathResult findPath(RoadGraph graph, long sourceNodeId, long targetNodeId);
}
