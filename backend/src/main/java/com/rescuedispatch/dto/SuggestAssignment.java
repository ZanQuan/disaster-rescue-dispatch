package com.rescuedispatch.dto;

import java.util.List;


public record SuggestAssignment(long teamId, int teamVersion, long requestId, int requestVersion,
                                double distanceMeters, double estimatedSeconds, double cost,
                                List<double[]> polyline) {
}
