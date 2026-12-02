package com.stj.khaiman.ticket.service;

import com.stj.khaiman.ticket.dto.request.CreateZoneRequest;
import com.stj.khaiman.ticket.dto.response.ZoneResponse;

public interface ZoneService {
    ZoneResponse createZone(Long eventId, CreateZoneRequest request);
}
