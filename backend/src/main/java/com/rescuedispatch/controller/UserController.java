package com.rescuedispatch.controller;

import java.util.List;
import java.util.Map;

import com.rescuedispatch.common.StubData;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/users")
@Tag(name = "1. Tài khoản và phân quyền")
public class UserController {

    @Operation(summary = "Xem danh sách tài khoản [ADMIN]")
    @GetMapping
    public List<Map<String, Object>> list() {
        return List.of(Map.<String, Object>of("id", 1L, "username", "admin", "role", "ADMIN", "active", true),
                Map.<String, Object>of("id", 2L, "username", "dispatcher01", "role", "DISPATCHER", "active", true));
    }

    @Operation(summary = "Tạo tài khoản [ADMIN]")
    @PostMapping
    public Map<String, Object> create(@RequestBody Map<String, Object> body) {
        return StubData.echoWithId(body, 100L);
    }

    @Operation(summary = "Sửa, khóa, đặt lại mật khẩu [ADMIN]")
    @PutMapping("/{id}")
    public Map<String, Object> update(@PathVariable long id, @RequestBody Map<String, Object> body) {
        return StubData.echoWithId(body, id);
    }
}
