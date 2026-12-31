package com.rescuedispatch.controller;

import java.util.List;
import java.util.Map;

import com.rescuedispatch.common.StubData;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/assembly-points")
@Tag(name = "2. Điểm tập kết và nguồn lực")
public class AssemblyPointController {

    @Operation(summary = "Danh sách điểm tập kết [Tất cả vai trò]")
    @GetMapping
    public List<Map<String, Object>> list() {
        return StubData.assemblyPoints();
    }

    @Operation(summary = "Thêm điểm tập kết, tự snap nút OSM [ADMIN, DISPATCHER]")
    @PostMapping
    public Map<String, Object> create(@RequestBody Map<String, Object> body) {
        return StubData.echoWithId(body, 100L);
    }

    @Operation(summary = "Sửa điểm tập kết [ADMIN, DISPATCHER]")
    @PutMapping("/{id}")
    public Map<String, Object> update(@PathVariable long id, @RequestBody Map<String, Object> body) {
        return StubData.echoWithId(body, id);
    }

    @Operation(summary = "Xóa điểm tập kết, chặn nếu còn đội xuất phát từ điểm [ADMIN, DISPATCHER]")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable long id) {
    }
}
