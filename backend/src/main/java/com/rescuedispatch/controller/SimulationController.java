package com.rescuedispatch.controller;

import java.util.List;
import java.util.Map;

import com.rescuedispatch.common.StubData;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/simulations")
@Tag(name = "8. Mô phỏng và thống kê")
public class SimulationController {

    @Operation(summary = "Danh sách kịch bản mẫu [ADMIN, DISPATCHER]")
    @GetMapping("/scenarios")
    public List<Map<String, Object>> scenarios() {
        return List.of(
                Map.<String, Object>of("id", 1L, "name", "Nhỏ: 5 đội, 8 điểm"),
                Map.<String, Object>of("id", 2L, "name", "Trung bình: 10 đội, 15 điểm"),
                Map.<String, Object>of("id", 3L, "name", "Lớn: 20 đội, 30 điểm"),
                Map.<String, Object>of("id", 4L, "name", "Ngập/chặn: 10 đội, 15 điểm, khóa 3 trục đường"),
                Map.<String, Object>of("id", 5L, "name", "Đủ slot: 10 đội, 12 điểm"));
    }

    @Operation(summary = "Chạy kịch bản mô phỏng, lưu kết quả vào simulation_runs [ADMIN, DISPATCHER]")
    @PostMapping("/run")
    public List<Map<String, Object>> run(@RequestBody Map<String, Object> body) {
        return List.of(
                Map.<String, Object>of("algorithmType", "GREEDY", "totalSeconds", 0.0),
                Map.<String, Object>of("algorithmType", "WEIGHTED", "totalSeconds", 0.0),
                Map.<String, Object>of("algorithmType", "HUNGARIAN", "totalSeconds", 0.0));
    }

    @Operation(summary = "Lưu kết quả phân bổ thủ công, MANUAL [ADMIN, DISPATCHER]")
    @PostMapping("/manual")
    public Map<String, Object> manual(@RequestBody Map<String, Object> body) {
        return Map.<String, Object>of("algorithmType", "MANUAL", "saved", true);
    }

    @Operation(summary = "Xuất kết quả so sánh ra CSV [ADMIN, DISPATCHER]")
    @GetMapping(value = "/export", produces = "text/csv")
    public String export() {
        return "algorithm,total_seconds,weighted_seconds,served_ratio\nGREEDY,0,0,0\n";
    }
}
