package com.stj.khaiman.event.controller;

import com.stj.khaiman.common.dto.response.ApiResponse;
import com.stj.khaiman.event.dto.request.CreateEventRequest;
import com.stj.khaiman.event.dto.request.UpdateEventRequest;
import com.stj.khaiman.event.dto.response.EventResponse;
import com.stj.khaiman.event.service.EventService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/events")
@RequiredArgsConstructor
public class EventController {
    private final EventService eventService;

    @PostMapping
    @PreAuthorize("hasAuthority('EVENT_CREATE')")
    public ResponseEntity<ApiResponse<EventResponse>> createEvent(@AuthenticationPrincipal Jwt jwt ,@RequestBody @Valid CreateEventRequest request) {
        Long userId = Long.parseLong(jwt.getSubject());
        EventResponse response = eventService.createEvent(userId, request);

        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success("Create Event success", response));
    }

    @PutMapping("/{eventId}")
    @PreAuthorize("hasAuthority('EVENT_UPDATE')")
    public ResponseEntity<ApiResponse<EventResponse>> updateEvent(
            @PathVariable Long eventId,
            @AuthenticationPrincipal Jwt jwt,
            @RequestBody @Valid UpdateEventRequest request) {

        Long userId = Long.parseLong(jwt.getSubject());

        EventResponse response = eventService.updateEvent(eventId, userId, request);

        return ResponseEntity.ok(ApiResponse.success("Update Event success", response));
    }

}
