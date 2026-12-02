package com.stj.khaiman.event.dto.response;

import com.stj.khaiman.event.enums.SessionStatus;
import jakarta.persistence.Column;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;

import java.time.Instant;

public record EventSessionResponse(
        Long id,
        String name,
        Instant startTime,
        Instant endTime
) {
}
