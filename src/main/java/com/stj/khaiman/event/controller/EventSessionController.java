package com.stj.khaiman.event.controller;

import com.stj.khaiman.common.dto.response.ApiResponse;
import com.stj.khaiman.event.dto.request.CreateEventSessionRequest;
import com.stj.khaiman.event.dto.request.UpdateEventSessionRequest;
import com.stj.khaiman.event.dto.response.EventSessionResponse;
import com.stj.khaiman.event.service.EventSessionService;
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
public class EventSessionController {

    private final EventSessionService eventSessionService;

    @PreAuthorize("hasAuthority('EVENT_UPDATE')")
    @PostMapping("/{eventId}/sessions")
    public ResponseEntity<ApiResponse<EventSessionResponse>> createSession(
            @PathVariable Long eventId,
            @RequestBody @Valid CreateEventSessionRequest request){
        EventSessionResponse response = eventSessionService.createEventSession(eventId, request);

        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success("Create session success", response));
    }

    @PutMapping("/{eventId}/sessions/{sessionId}")
    public ResponseEntity<ApiResponse<EventSessionResponse>> updateSession(
            @PathVariable Long eventId,
            @PathVariable Long sessionId,
            @RequestBody @Valid UpdateEventSessionRequest request,
            @AuthenticationPrincipal Jwt jwt
            ){

        Long userId = Long.parseLong(jwt.getSubject());

        EventSessionResponse response = eventSessionService.updateEventSession(eventId, sessionId, userId, request);

        return ResponseEntity.ok(ApiResponse.success("Update session success", response));
    }

    @DeleteMapping("/{eventId}/sessions/{sessionId}")
    public ResponseEntity<ApiResponse<String>> deleteSession(
            @PathVariable Long eventId,
            @PathVariable Long sessionId
    ){
        eventSessionService.deleteEventSession(eventId, sessionId);

        return ResponseEntity.ok(ApiResponse.success("Delete session success", null));
    }
}
