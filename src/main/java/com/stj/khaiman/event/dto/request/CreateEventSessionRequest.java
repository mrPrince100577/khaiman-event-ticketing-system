package com.stj.khaiman.event.dto.request;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.Instant;

public record CreateEventSessionRequest(
        @NotBlank(message = "Session's name must not be blank")
        @Size(min = 1, max = 255, message = "Session's name must from 1-255 characters")
        String name,

        @NotNull(message = "Start time must not be null")
        @Future(message = "Start time must be in the future")
        Instant startTime,

        @NotNull(message = "End time must not be null")
        @Future(message = "End time must be in the future")
        Instant endTime
) {
}
