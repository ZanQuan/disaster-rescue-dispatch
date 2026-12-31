package com.rescuedispatch.routing;

/** Công thức Haversine theo SRS mục 9.1 (đơn vị mét). Dùng cho trọng số cạnh và heuristic của A*. */
public final class Haversine {

    private static final double EARTH_RADIUS_METERS = 6371000.0;

    private Haversine() {
    }

    public static double meters(double lat1, double lon1, double lat2, double lon2) {
        double dLat = Math.toRadians(lat2 - lat1);
        double dLon = Math.toRadians(lon2 - lon1);
        double a = Math.sin(dLat / 2) * Math.sin(dLat / 2)
                + Math.cos(Math.toRadians(lat1)) * Math.cos(Math.toRadians(lat2))
                * Math.sin(dLon / 2) * Math.sin(dLon / 2);
        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
        return EARTH_RADIUS_METERS * c;
    }
}
