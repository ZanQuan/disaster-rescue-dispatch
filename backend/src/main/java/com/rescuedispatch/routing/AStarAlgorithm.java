package com.rescuedispatch.routing;

/** TODO (Quân): f(n) = g(n) + h(n), h(n) = Haversine(n, đích) / V_max (SRS mục 9.1). */
public class AStarAlgorithm implements ShortestPathAlgorithm {

    @Override
    public String name() {
        return "ASTAR";
    }

    @Override
    public PathResult findPath(RoadGraph graph, long sourceNodeId, long targetNodeId) {
        throw new UnsupportedOperationException("TODO: cài đặt A*");
    }
}
