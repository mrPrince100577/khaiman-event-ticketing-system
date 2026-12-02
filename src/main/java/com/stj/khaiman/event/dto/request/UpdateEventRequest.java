package com.stj.khaiman.event.dto.request;

import com.stj.khaiman.event.enums.EventCategory;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record UpdateEventRequest(
        @NotBlank(message = "Event's title must not be blank")
        @Size(max = 255, min = 1, message = "Event's title length must from 1-255 characters")
        String title,

        @Size(max = 10000, message = "Event's description length can not exceed 10.000 characters")
        String description,

        @NotNull(message = "Event's category must not be null")
        EventCategory eventCategory,

        @Size(max = 255, min = 1, message = "Event's poster url length must from 1-255 characters")
        @Pattern(regexp = "^https?://.+", message = "Poster URL must start with http:// or https://")
        String posterUrl,

        @NotBlank(message = "Event's venue name must not be blank")
        @Size(max = 255, min = 1, message = "Event's venue name length must from 1-255 characters")
        String venueName,

        @NotBlank(message = "Event's address must not be blank")
        @Size(max = 255, min = 1, message = "Event's address length must from 1-255 characters")
        String address,

        @NotBlank(message = "Event's city must not be blank")
        @Size(max = 100, min = 1, message = "Event's city length must from 1-100 characters")
        String city
) {
}
