package com.rescuedispatch.controller;

import java.util.List;
import java.util.Map;

import com.rescuedispatch.common.StubData;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/requests")
@Tag(name = "4. Yêu cầu cứu trợ và sự cố đường")
public class RescueRequestController {

    @Operation(summary = "Danh sách yêu cầu cứu trợ, lọc theo status, urgency [Tất cả vai trò]")
    @GetMapping
    public List<Map<String, Object>> list(@RequestParam(required = false) String status,
                                          @RequestParam(required = false) String urgency) {
        return StubData.rescueRequests();
    }

    @Operation(summary = "Tạo yêu cầu cứu trợ, trạng thái đầu PENDING [Tất cả vai trò]")
    @PostMapping
    public Map<String, Object> create(@RequestBody Map<String, Object> body) {
        Map<String, Object> result = StubData.echoWithId(body, 103L);
        result.put("status", "PENDING");
        return result;
    }

    @Operation(summary = "Hủy yêu cầu [ADMIN, DISPATCHER]")
    @PatchMapping("/{id}/cancel")
    public Map<String, Object> cancel(@PathVariable long id) {
        return Map.<String, Object>of("id", id, "status", "CANCELLED");
    }
}
