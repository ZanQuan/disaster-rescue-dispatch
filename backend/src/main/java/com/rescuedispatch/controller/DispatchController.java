package com.rescuedispatch.controller;

import java.util.List;
import java.util.Map;

import com.rescuedispatch.common.StubData;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import com.rescuedispatch.dto.*;

@RestController
@RequestMapping("/api/v1/dispatch")
@Tag(name = "6. Phân bổ và giao nhiệm vụ")
public class DispatchController {

    @Operation(summary = "Chạy thuật toán phân bổ GREEDY/WEIGHTED/HUNGARIAN, trả về đề xuất chưa ghi CSDL [ADMIN, DISPATCHER]")
    @PostMapping("/suggest")
    public SuggestResponse suggest(@RequestBody SuggestRequest request) {
        SuggestAssignment a = new SuggestAssignment(1L, 3, 101L, 0, 2450.0, 420.0, 2100.0,
                StubData.samplePolyline());
        return new SuggestResponse(List.of(a), List.of(102L));
    }

    @Operation(summary = "Xác nhận giao nhiệm vụ chính thức và đẩy thông báo WebSocket [ADMIN, DISPATCHER]")
    @PostMapping("/confirm")
    public ConfirmResponse confirm(@RequestBody ConfirmRequest request) {
        return new ConfirmResponse(List.of(501L));
    }
}
