package com.stj.khaiman.event.dto.response;

import java.time.Instant;

public record EventSessionResponse(
        Long id,
        String name,
        Instant startTime,
        Instant endTime
) {
}
