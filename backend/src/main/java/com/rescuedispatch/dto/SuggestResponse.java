package com.rescuedispatch.dto;

import java.util.List;


public record SuggestResponse(List<SuggestAssignment> assignments, List<Long> unassignedRequestIds) {
}
