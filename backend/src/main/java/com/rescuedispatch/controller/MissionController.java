package com.rescuedispatch.controller;

import java.util.List;
import java.util.Map;

import com.rescuedispatch.common.StubData;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import com.rescuedispatch.dto.StatusUpdateRequest;

@RestController
@RequestMapping("/api/v1/missions")
@Tag(name = "7. Nhiệm vụ (Android)")
public class MissionController {

    @Operation(summary = "Android lấy danh sách nhiệm vụ của đội mình [RESCUE_TEAM]")
    @GetMapping("/my-team")
    public List<Map<String, Object>> myTeam() {
        return List.of(StubData.mission());
    }

    @Operation(summary = "Cập nhật trạng thái ASSIGNED -> EN_ROUTE -> ON_SITE -> COMPLETED [RESCUE_TEAM, DISPATCHER]")
    @PatchMapping("/{id}/status")
    public Map<String, Object> updateStatus(@PathVariable long id, @RequestBody StatusUpdateRequest body) {
        return Map.<String, Object>of("id", id, "status", body.status());
    }

    @Operation(summary = "Hủy nhiệm vụ để giao lại [ADMIN, DISPATCHER]")
    @PatchMapping("/{id}/cancel")
    public Map<String, Object> cancel(@PathVariable long id) {
        return Map.<String, Object>of("id", id, "status", "CANCELLED");
    }

    @Operation(summary = "Tính lại và lưu lộ trình bằng A* [RESCUE_TEAM, ADMIN, DISPATCHER]")
    @PostMapping("/{id}/reroute")
    public Map<String, Object> reroute(@PathVariable long id) {
        return Map.<String, Object>of("id", id, "distanceMeters", 2600.0, "estimatedSeconds", 450.0,
                "polyline", StubData.samplePolyline());
    }
}
