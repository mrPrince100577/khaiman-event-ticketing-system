package com.stj.khaiman.ticket.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record UpdateZoneRequest(
        @NotBlank(message = "Zone's name must not be blank")
        @Size(min = 1, max = 255, message = "Zone's name must from 1-255 characters")
        String name,

        @Size(max = 10000, message = "Zone's description must not exceed 10.000 characters")
        String description,

        @Positive(message = "Default Capacity must greater than 0")
        int defaultCapacity
) {
}
