package com.rescuedispatch.controller;

import java.util.List;
import java.util.Map;

import com.rescuedispatch.common.StubData;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/resources")
@Tag(name = "2. Điểm tập kết và nguồn lực")
public class ResourceController {

    @Operation(summary = "Xem nguồn lực [ADMIN, DISPATCHER; RESCUE_TEAM chỉ xem]")
    @GetMapping
    public List<Map<String, Object>> list() {
        return StubData.resources();
    }

    @Operation(summary = "Thêm nguồn lực [ADMIN, DISPATCHER]")
    @PostMapping
    public Map<String, Object> create(@RequestBody Map<String, Object> body) {
        return StubData.echoWithId(body, 100L);
    }

    @Operation(summary = "Sửa nguồn lực [ADMIN, DISPATCHER]")
    @PutMapping("/{id}")
    public Map<String, Object> update(@PathVariable long id, @RequestBody Map<String, Object> body) {
        return StubData.echoWithId(body, id);
    }

    @Operation(summary = "Xóa nguồn lực [ADMIN, DISPATCHER]")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable long id) {
    }

    @Operation(summary = "Điều chuyển nguồn lực giữa hai điểm tập kết [ADMIN, DISPATCHER]")
    @PostMapping("/transfer")
    public Map<String, Object> transfer(@RequestBody Map<String, Object> body) {
        return Map.<String, Object>of("message", "Điều chuyển thành công (stub)");
    }
}
