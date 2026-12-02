package com.stj.khaiman.ticket.dto.response;

public record ZoneResponse(
        Long id,
        String name,
        String description,
        int defaultCapacity
) {
}
