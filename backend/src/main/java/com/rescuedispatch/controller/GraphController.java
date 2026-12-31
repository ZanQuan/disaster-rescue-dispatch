package com.rescuedispatch.controller;

import java.util.List;
import java.util.Map;

import com.rescuedispatch.common.StubData;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import com.rescuedispatch.service.GraphService;

@RestController
@RequestMapping("/api/v1/graph")
@Tag(name = "5. Đồ thị và tìm đường")
public class GraphController {

    private final GraphService graphService;

    public GraphController(GraphService graphService) {
        this.graphService = graphService;
    }

    @Operation(summary = "Số đỉnh, số cạnh của đồ thị [ADMIN, DISPATCHER]")
    @GetMapping("/stats")
    public Map<String, Object> stats() {
        return graphService.stats();
    }
}
