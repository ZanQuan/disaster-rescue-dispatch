package com.rescuedispatch.dto;


/** status: ASSIGNED -> EN_ROUTE -> ON_SITE -> COMPLETED. */
public record StatusUpdateRequest(String status) {
}
