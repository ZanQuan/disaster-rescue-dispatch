package com.rescuedispatch.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

/**
 * Test case ở SRS mục 9.4. Bỏ @Disabled khi HungarianAllocator đã cài đặt xong.
 *
 * X là CRITICAL (5), Y là LOW (1). Đội A đến X/Y mất 10/10 phút, đội B mất 20/40 phút.
 * Gán A->X, B->Y có tổng chi phí 90 phút-trọng số, thấp hơn A->Y, B->X là 110.
 */
class HungarianAllocatorTest {

    @Disabled("TODO: bỏ dòng này khi đã cài đặt HungarianAllocator")
    @Test
    void criticalRequestGetsFasterTeam() {
        List<TeamSlot> teams = List.of(new TeamSlot(1L, 1), new TeamSlot(2L, 1));
        List<RequestItem> requests = List.of(new RequestItem(10L, 5.0, 1), new RequestItem(20L, 1.0, 2));
        double[][] t = {
                {600, 600},
                {1200, 2400}
        };

        List<Assignment> result = new HungarianAllocator().allocate(teams, requests, t);

        assertEquals(2, result.size());
        assertTrue(result.stream().anyMatch(a -> a.teamId() == 1L && a.requestId() == 10L));
        assertTrue(result.stream().anyMatch(a -> a.teamId() == 2L && a.requestId() == 20L));
        assertEquals(5400.0, result.stream().mapToDouble(Assignment::cost).sum(), 1e-6);
    }
}
