package com.rescuedispatch.controller;

import java.util.List;
import java.util.Map;

import com.rescuedispatch.common.StubData;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import com.rescuedispatch.dto.ApprovalRequest;

@RestController
@RequestMapping("/api/v1/hazards")
@Tag(name = "4. Yêu cầu cứu trợ và sự cố đường")
public class HazardController {

    @Operation(summary = "Các đoạn đường đang ngập hoặc chặn, is_active = 1 [Tất cả vai trò]")
    @GetMapping
    public List<Map<String, Object>> list() {
        return StubData.hazards();
    }

    @Operation(summary = "Báo đường ngập/chặn: ADMIN, DISPATCHER áp dụng ngay, RESCUE_TEAM chờ duyệt [Tất cả vai trò]")
    @PostMapping
    public Map<String, Object> create(@RequestBody Map<String, Object> body) {
        return StubData.echoWithId(body, 100L);
    }

    @Operation(summary = "Gỡ cảnh báo ngập/chặn, khôi phục cạnh [ADMIN, DISPATCHER]")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void remove(@PathVariable long id) {
    }

    @Operation(summary = "Duyệt hoặc từ chối báo cáo đường [ADMIN, DISPATCHER]")
    @PatchMapping("/{id}/approval")
    public Map<String, Object> approval(@PathVariable long id, @RequestBody ApprovalRequest body) {
        return Map.<String, Object>of("id", id, "approvalStatus", body.approvalStatus());
    }
}
