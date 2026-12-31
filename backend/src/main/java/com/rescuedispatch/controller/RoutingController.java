package com.rescuedispatch.controller;

import java.util.List;
import java.util.Map;

import com.rescuedispatch.common.StubData;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import com.rescuedispatch.routing.Haversine;
import com.rescuedispatch.routing.PathResult;

@RestController
@RequestMapping("/api/v1/routing")
@Tag(name = "5. Đồ thị và tìm đường")
public class RoutingController {

    @Operation(summary = "Tìm đường Dijkstra/A* [Tất cả vai trò]. Stub: đường thẳng giữa hai điểm, tốc độ 30 km/h")
    @GetMapping("/shortest-path")
    public PathResult shortestPath(@RequestParam double fromLat, @RequestParam double fromLng,
                                   @RequestParam double toLat, @RequestParam double toLng,
                                   @RequestParam(defaultValue = "ASTAR") String algo,
                                   @RequestParam(defaultValue = "false") boolean compareWithJGraphT) {
        double meters = Haversine.meters(fromLat, fromLng, toLat, toLng);
        double seconds = meters / (30_000.0 / 3600.0);
        List<double[]> line = List.of(new double[] {fromLat, fromLng}, new double[] {toLat, toLng});
        return new PathResult(meters, seconds, 0, 0L, line, compareWithJGraphT ? Double.valueOf(0.0) : null);
    }
}
