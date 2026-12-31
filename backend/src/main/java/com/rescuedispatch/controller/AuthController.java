package com.rescuedispatch.controller;

import java.util.List;
import java.util.Map;

import com.rescuedispatch.common.StubData;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import com.rescuedispatch.dto.LoginRequest;
import com.rescuedispatch.dto.LoginResponse;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/auth")
@Tag(name = "1. Tài khoản và phân quyền")
public class AuthController {

    @Operation(summary = "Đăng nhập [Public]. TODO: kiểm tra BCrypt, cấp JWT. Stub: username bắt đầu bằng team -> vai trò RESCUE_TEAM")
    @PostMapping("/login")
    public LoginResponse login(@Valid @RequestBody LoginRequest request) {
        boolean team = request.username().startsWith("team");
        return new LoginResponse("stub-jwt-token", team ? "RESCUE_TEAM" : "DISPATCHER",
                team ? Long.valueOf(1L) : null, team ? "Đội trưởng 01" : "Điều phối viên mẫu");
    }
}
