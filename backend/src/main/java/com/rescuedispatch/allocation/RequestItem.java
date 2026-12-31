package com.rescuedispatch.allocation;

/**
 * Một yêu cầu cứu trợ cần phân bổ.
 *
 * @param weightFactor hệ số khẩn cấp (LOW 1, MEDIUM 2, HIGH 3, CRITICAL 5)
 * @param createdOrder thứ tự tạo, số nhỏ hơn là tạo trước
 */
public record RequestItem(long requestId, double weightFactor, int createdOrder) {
}
