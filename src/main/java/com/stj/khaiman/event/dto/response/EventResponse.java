package com.stj.khaiman.event.dto.response;

import com.stj.khaiman.event.enums.EventCategory;
import com.stj.khaiman.event.enums.EventStatus;

public record EventResponse(
        Long id,
        String title,
        String description,
        EventCategory eventCategory,
        String posterUrl,
        String venueName,
        String address,
        String city,
        EventStatus status
) {
}
