package com.rescuedispatch.dto;

import java.util.List;


public record ConfirmRequest(String algorithm, List<ConfirmAssignment> assignments) {
}
