package com.rescuedispatch.dto;


/** Gói tin STOMP: client gửi /app/team/location, server phát /topic/locations. */
public record LocationMessage(long teamId, double lat, double lng, String timestamp) {
}
