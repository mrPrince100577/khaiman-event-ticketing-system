package com.stj.khaiman.event.service;

import com.stj.khaiman.event.dto.request.CreateEventSessionRequest;
import com.stj.khaiman.event.dto.request.UpdateEventSessionRequest;
import com.stj.khaiman.event.dto.response.EventSessionResponse;

public interface EventSessionService {
    EventSessionResponse createEventSession(Long eventId, CreateEventSessionRequest request);

    EventSessionResponse updateEventSession(Long eventId, Long sessionId, Long userId, UpdateEventSessionRequest request);

    void deleteEventSession(Long eventId, Long sessionId);
}
