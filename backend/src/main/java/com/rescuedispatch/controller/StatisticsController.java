package com.rescuedispatch.controller;

import java.util.List;
import java.util.Map;

import com.rescuedispatch.common.StubData;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/statistics")
@Tag(name = "8. Mô phỏng và thống kê")
public class StatisticsController {

    @Operation(summary = "Số liệu thống kê tổng quan [ADMIN, DISPATCHER]")
    @GetMapping("/summary")
    public Map<String, Object> summary() {
        return Map.<String, Object>of("totalRequests", 2, "pending", 2, "inProgress", 0, "completed", 0,
                "teamsAvailable", 2, "teamsBusy", 0);
    }
}
