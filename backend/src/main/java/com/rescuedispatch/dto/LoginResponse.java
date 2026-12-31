package com.rescuedispatch.dto;


public record LoginResponse(String token, String role, Long teamId, String fullName) {
}
