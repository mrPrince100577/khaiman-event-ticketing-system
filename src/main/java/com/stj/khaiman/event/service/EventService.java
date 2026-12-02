package com.stj.khaiman.event.service;

import com.stj.khaiman.event.dto.request.CreateEventRequest;
import com.stj.khaiman.event.dto.request.UpdateEventRequest;
import com.stj.khaiman.event.dto.response.EventResponse;

public interface EventService {
    EventResponse createEvent(Long userId, CreateEventRequest request);

    EventResponse updateEvent(Long eventId, Long userId, UpdateEventRequest request);

}
