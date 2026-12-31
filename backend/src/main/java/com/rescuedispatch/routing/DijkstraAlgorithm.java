package com.rescuedispatch.routing;

/** TODO (Quân): tự cài đặt, PriorityQueue (min-heap) theo g(n), bỏ qua cạnh isBlocked. */
public class DijkstraAlgorithm implements ShortestPathAlgorithm {

    @Override
    public String name() {
        return "DIJKSTRA";
    }

    @Override
    public PathResult findPath(RoadGraph graph, long sourceNodeId, long targetNodeId) {
        throw new UnsupportedOperationException("TODO: cài đặt Dijkstra");
    }
}
