package com.rescuedispatch.controller;

import java.util.List;
import java.util.Map;

import com.rescuedispatch.common.StubData;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import com.rescuedispatch.dto.LocationUpdate;

@RestController
@RequestMapping("/api/v1/teams")
@Tag(name = "3. Đội cứu hộ và GPS")
public class TeamController {

    @Operation(summary = "Danh sách đội cứu hộ và vị trí GPS hiện tại [ADMIN, DISPATCHER]")
    @GetMapping
    public List<Map<String, Object>> list() {
        return StubData.teams();
    }

    @Operation(summary = "Tạo đội [ADMIN, DISPATCHER]")
    @PostMapping
    public Map<String, Object> create(@RequestBody Map<String, Object> body) {
        return StubData.echoWithId(body, 100L);
    }

    @Operation(summary = "Sửa đội [ADMIN, DISPATCHER]")
    @PutMapping("/{id}")
    public Map<String, Object> update(@PathVariable long id, @RequestBody Map<String, Object> body) {
        return StubData.echoWithId(body, id);
    }

    @Operation(summary = "Cập nhật GPS dự phòng khi rớt WebSocket [RESCUE_TEAM]. TODO: lấy teamId từ JWT")
    @PutMapping("/{id}/location")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void updateLocation(@PathVariable long id, @RequestBody LocationUpdate body) {
    }
}
