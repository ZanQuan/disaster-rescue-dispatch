package com.rescuedispatch.service;

import java.util.Map;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

import com.rescuedispatch.routing.RoadGraph;
import org.springframework.stereotype.Service;

/**
 * Giữ đồ thị đường đi trong RAM. Mọi thao tác đọc (tìm đường) dùng khóa đọc, cập nhật đường ngập/chặn
 * dùng khóa ghi để thread-safe (SRS YPCN-3.1).
 *
 * TODO (Quân): nạp đồ thị OSM khi khởi động (YC-5.1), snap tọa độ về nút gần nhất,
 * áp dụng / gỡ sự cố đường (FLOODED, BLOCKED).
 */
@Service
public class GraphService {

    private final ReadWriteLock lock = new ReentrantReadWriteLock();
    private RoadGraph graph = new RoadGraph();

    public Map<String, Object> stats() {
        lock.readLock().lock();
        try {
            return Map.<String, Object>of("vertices", graph.vertexCount(), "edges", graph.edgeCount(),
                    "loaded", false);
        } finally {
            lock.readLock().unlock();
        }
    }
}
