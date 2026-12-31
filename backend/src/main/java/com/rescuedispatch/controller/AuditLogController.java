package com.rescuedispatch.controller;

import java.util.List;
import java.util.Map;

import com.rescuedispatch.common.StubData;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/audit-logs")
@Tag(name = "9. Quản trị")
public class AuditLogController {

    @Operation(summary = "Tra cứu nhật ký hệ thống, chỉ xem [ADMIN]")
    @GetMapping
    public List<Map<String, Object>> list(@RequestParam(required = false) String action,
                                          @RequestParam(required = false) Long userId) {
        return List.of(Map.<String, Object>of("id", 1L, "action", "LOGIN", "username", "admin",
                "ipAddress", "127.0.0.1"));
    }
}
