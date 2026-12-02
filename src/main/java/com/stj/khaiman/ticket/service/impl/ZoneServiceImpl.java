package com.stj.khaiman.ticket.service.impl;

import com.stj.khaiman.common.exception.AppException;
import com.stj.khaiman.event.entity.EventEntity;
import com.stj.khaiman.event.entity.EventSessionEntity;
import com.stj.khaiman.event.exception.EventErrorCode;
import com.stj.khaiman.event.repository.EventRepository;
import com.stj.khaiman.event.repository.EventSessionRepository;
import com.stj.khaiman.event.service.EventSessionService;
import com.stj.khaiman.ticket.dto.request.CreateZoneRequest;
import com.stj.khaiman.ticket.dto.response.ZoneResponse;
import com.stj.khaiman.ticket.entity.ZoneEntity;
import com.stj.khaiman.ticket.mapper.ZoneMapper;
import com.stj.khaiman.ticket.repository.ZoneRepository;
import com.stj.khaiman.ticket.service.ZoneInventoryService;
import com.stj.khaiman.ticket.service.ZoneService;
import com.stj.khaiman.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ZoneServiceImpl implements ZoneService {
    private final ZoneRepository zoneRepository;
    private final EventRepository eventRepository;
    private final ZoneMapper zoneMapper;
    private final EventSessionRepository eventSessionRepository;
    private final ZoneInventoryService zoneInventoryService;

    @Override
    @Transactional
    public ZoneResponse createZone(Long eventId, CreateZoneRequest request) {
        EventEntity event = eventRepository.findById(eventId)
                .orElseThrow(() -> new AppException(EventErrorCode.EVENT_NOT_FOUND));

        if(zoneRepository.existByZoneName(request.name(), eventId)){
            throw new AppException(EventErrorCode.ZONE_NAME_EXISTED);
        }

        ZoneEntity zone = zoneMapper.toZoneEntity(request);
        zone.setEvent(event);
        zoneRepository.save(zone);

        List<EventSessionEntity> eventSessionEntityList = eventSessionRepository.findByEventIdAndIsDeleteFalse(event.getId());

        if(!eventSessionEntityList.isEmpty()){
            for(EventSessionEntity eventSession : eventSessionEntityList){
                zoneInventoryService.createZoneInventory(eventSession, zone);
            }
        }

        return zoneMapper.toZoneResponse(zone);
    }



}
