package com.stj.khaiman.event.service.impl;

import com.stj.khaiman.auth.exception.AuthenticationErrorCode;
import com.stj.khaiman.common.exception.AppException;
import com.stj.khaiman.event.dto.request.CreateEventSessionRequest;
import com.stj.khaiman.event.dto.request.UpdateEventSessionRequest;
import com.stj.khaiman.event.dto.response.EventSessionResponse;
import com.stj.khaiman.event.entity.EventEntity;
import com.stj.khaiman.event.entity.EventSessionEntity;
import com.stj.khaiman.event.enums.SessionStatus;
import com.stj.khaiman.event.exception.EventErrorCode;
import com.stj.khaiman.event.mapper.EventSessionMapper;
import com.stj.khaiman.event.repository.EventRepository;
import com.stj.khaiman.event.repository.EventSessionRepository;
import com.stj.khaiman.event.service.EventSessionService;
import com.stj.khaiman.ticket.entity.ZoneEntity;
import com.stj.khaiman.ticket.repository.ZoneRepository;
import com.stj.khaiman.ticket.service.ZoneInventoryService;
import com.stj.khaiman.ticket.service.ZoneService;
import com.stj.khaiman.user.entity.UserEntity;
import com.stj.khaiman.user.exception.UserErrorCode;
import com.stj.khaiman.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Objects;

@Service
@RequiredArgsConstructor
public class EventSessionServiceImpl implements EventSessionService {
    private final EventSessionRepository eventSessionRepository;
    private final EventSessionMapper eventSessionMapper;
    private final EventRepository eventRepository;
    private final ZoneInventoryService zoneInventoryService;
    private final ZoneRepository zoneRepository;
    private final UserRepository userRepository;

    @Override
    @Transactional
    public EventSessionResponse createEventSession(Long eventId, CreateEventSessionRequest request) {
        EventEntity event = eventRepository.findById(eventId)
                .orElseThrow(() -> new AppException(EventErrorCode.EVENT_NOT_FOUND));
        /*if(eventSessionRepository.existByEventSessionName(request.name(), eventId)){
            throw new AppException(EventErrorCode.SESSION_NAME_EXISTED);
        }*/
        EventSessionEntity session = eventSessionMapper.toEventSessionEntity(request);

        session.setEvent(event);
        session.setSessionStatus(SessionStatus.SCHEDULED);

        eventSessionRepository.save(session);

        List<ZoneEntity> zoneEntityList = zoneRepository.findByEventId(eventId);
        if(!zoneEntityList.isEmpty()){
            for(ZoneEntity zoneEntity : zoneEntityList){
                zoneInventoryService.createZoneInventory(session, zoneEntity);
            }
        }

        return eventSessionMapper.toEventSessionResponse(session);
    }

    @Override
    @Transactional
    public EventSessionResponse updateEventSession(Long eventId, Long sessionId, Long userId, UpdateEventSessionRequest request) {
        EventEntity event = eventRepository.findById(eventId)
                .orElseThrow(() -> new AppException(EventErrorCode.EVENT_NOT_FOUND));

        UserEntity user = userRepository.findById(userId)
                .orElseThrow(() -> new AppException(UserErrorCode.USER_NOT_FOUND));

        if(user.getCompany() == null){
            throw new AppException(UserErrorCode.COMPANY_REQUIRED);
        }

        if(!Objects.equals(event.getCompany().getId(), user.getCompany().getId())){
            throw new AppException(AuthenticationErrorCode.ACCESS_DENIED);
        }

        EventSessionEntity eventSession = eventSessionRepository.findById(sessionId)
                .orElseThrow(() -> new AppException(EventErrorCode.SESSION_NOT_FOUND));

        eventSessionMapper.updateEvent(request, eventSession);

        return eventSessionMapper.toEventSessionResponse(eventSession);
    }

    @Override
    @Transactional
    public void deleteEventSession(Long eventId, Long sessionId) {
        EventEntity event = eventRepository.findById(eventId)
                .orElseThrow(() -> new AppException(EventErrorCode.EVENT_NOT_FOUND));

        EventSessionEntity eventSession = eventSessionRepository.findById(sessionId)
                .orElseThrow(() -> new AppException(EventErrorCode.SESSION_NOT_FOUND));

        eventSessionRepository.softDelete(eventId, sessionId);

    }
}
