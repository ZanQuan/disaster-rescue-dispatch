package com.rescuedispatch.dto;


/** Body của PUT /api/v1/teams/{id}/location (dự phòng khi rớt WebSocket). */
public record LocationUpdate(double latitude, double longitude, String timestamp) {
}
