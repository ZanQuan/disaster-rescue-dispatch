package com.rescuedispatch.dto;

import java.util.List;


public record SuggestRequest(List<Long> requestIds, String algorithm) {
}
