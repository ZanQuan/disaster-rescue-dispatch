package com.rescuedispatch.routing;

import java.util.List;

/**
 * Kết quả tìm đường (SRS YC-5.2).
 *
 * @param polyline             danh sách [lat, lng] để vẽ lên Leaflet/osmdroid
 * @param jgraphtDiffSeconds   chênh lệch so với JGraphT khi bật compareWithJGraphT, null nếu không so sánh
 */
public record PathResult(double distanceMeters, double durationSeconds, int visitedNodes, long runtimeMs,
                         List<double[]> polyline, Double jgraphtDiffSeconds) {
}
