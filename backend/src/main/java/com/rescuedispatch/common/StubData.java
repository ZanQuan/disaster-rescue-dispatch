package com.rescuedispatch.common;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Dữ liệu mẫu cho các endpoint stub. Xóa dần khi thay bằng code thật.
 * Tọa độ nằm quanh trung tâm TP. Đà Lạt, chỉ để minh họa.
 */
public final class StubData {

    private StubData() {
    }

    public static List<double[]> samplePolyline() {
        return List.of(new double[] {11.9404, 108.4583}, new double[] {11.9431, 108.4420});
    }

    public static Map<String, Object> echoWithId(Map<String, Object> body, long id) {
        Map<String, Object> m = new LinkedHashMap<>(body);
        m.put("id", id);
        return m;
    }

    public static List<Map<String, Object>> assemblyPoints() {
        return List.of(
                Map.<String, Object>of("id", 1L, "name", "Điểm tập kết mẫu 1", "latitude", 11.9404,
                        "longitude", 108.4583, "capacity", 200, "status", "ACTIVE"),
                Map.<String, Object>of("id", 2L, "name", "Điểm tập kết mẫu 2", "latitude", 11.9431,
                        "longitude", 108.4420, "capacity", 150, "status", "ACTIVE"),
                Map.<String, Object>of("id", 3L, "name", "Điểm tập kết mẫu 3", "latitude", 11.9250,
                        "longitude", 108.4500, "capacity", 100, "status", "FULL"));
    }

    public static List<Map<String, Object>> resources() {
        return List.of(
                Map.<String, Object>of("id", 1L, "assemblyPointId", 1L, "name", "Xuồng cứu hộ",
                        "category", "VEHICLE", "quantity", 4, "unit", "chiếc"),
                Map.<String, Object>of("id", 2L, "assemblyPointId", 1L, "name", "Mì gói",
                        "category", "SUPPLY", "quantity", 120, "unit", "thùng"));
    }

    public static List<Map<String, Object>> teams() {
        return List.of(
                Map.<String, Object>of("id", 1L, "name", "Đội cứu hộ 01", "assemblyPointId", 1L,
                        "status", "AVAILABLE", "capacity", 2, "currentLat", 11.9404, "currentLng", 108.4583),
                Map.<String, Object>of("id", 2L, "name", "Đội cứu hộ 02", "assemblyPointId", 2L,
                        "status", "AVAILABLE", "capacity", 1, "currentLat", 11.9431, "currentLng", 108.4420));
    }

    public static List<Map<String, Object>> rescueRequests() {
        return List.of(
                Map.<String, Object>of("id", 101L, "latitude", 11.9500, "longitude", 108.4400,
                        "victimCount", 5, "urgency", "CRITICAL", "status", "PENDING"),
                Map.<String, Object>of("id", 102L, "latitude", 11.9300, "longitude", 108.4650,
                        "victimCount", 2, "urgency", "LOW", "status", "PENDING"));
    }

    public static List<Map<String, Object>> hazards() {
        return List.of(
                Map.<String, Object>of("id", 1L, "fromNodeId", 1001L, "toNodeId", 1002L,
                        "hazardType", "FLOODED", "weightMultiplier", 3.0, "approvalStatus", "APPROVED",
                        "active", true));
    }

    public static Map<String, Object> mission() {
        return Map.<String, Object>of("id", 501L, "requestId", 101L, "status", "ASSIGNED",
                "urgency", "CRITICAL", "victimCount", 5, "distanceMeters", 2450.0,
                "estimatedSeconds", 420.0, "description", "Nhiệm vụ mẫu",
                "polyline", samplePolyline());
    }
}
