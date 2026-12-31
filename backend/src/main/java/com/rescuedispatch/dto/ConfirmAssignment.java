package com.rescuedispatch.dto;


public record ConfirmAssignment(long teamId, int teamVersion, long requestId, int requestVersion) {
}
