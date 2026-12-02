package com.stj.khaiman.ticket.controller;

import com.stj.khaiman.common.dto.response.ApiResponse;
import com.stj.khaiman.ticket.dto.request.CreateZoneRequest;
import com.stj.khaiman.ticket.dto.response.ZoneResponse;
import com.stj.khaiman.ticket.service.ZoneService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/events")
@RequiredArgsConstructor
public class ZoneController {
    private final ZoneService zoneService;

    @PostMapping("/{eventId}/zones")
    @PreAuthorize("hasAuthority('EVENT_UPDATE')")
    public ResponseEntity<ApiResponse<ZoneResponse>> createZone(@PathVariable @Valid Long eventId, @RequestBody @Valid CreateZoneRequest request){
        ZoneResponse response = zoneService.createZone(eventId, request);

        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success("Create Zone success", response));
    }


}
