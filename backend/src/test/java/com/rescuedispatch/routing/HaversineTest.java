package com.rescuedispatch.routing;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class HaversineTest {

    @Test
    void samePointIsZero() {
        assertEquals(0.0, Haversine.meters(11.9404, 108.4583, 11.9404, 108.4583), 1e-9);
    }

    @Test
    void oneDegreeOfLatitudeIsAbout111Km() {
        assertEquals(111194.93, Haversine.meters(0, 0, 1, 0), 1.0);
    }

    @Test
    void isSymmetric() {
        double ab = Haversine.meters(11.9404, 108.4583, 11.9431, 108.4420);
        double ba = Haversine.meters(11.9431, 108.4420, 11.9404, 108.4583);
        assertEquals(ab, ba, 1e-9);
    }
}
