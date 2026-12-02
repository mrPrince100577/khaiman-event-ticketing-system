package com.stj.khaiman.event.service.impl;

import com.stj.khaiman.auth.exception.AuthenticationErrorCode;
import com.stj.khaiman.common.exception.AppException;
import com.stj.khaiman.event.dto.request.CreateEventRequest;
import com.stj.khaiman.event.dto.request.UpdateEventRequest;
import com.stj.khaiman.event.dto.response.EventResponse;
import com.stj.khaiman.event.entity.EventEntity;
import com.stj.khaiman.event.enums.EventStatus;
import com.stj.khaiman.event.exception.EventErrorCode;
import com.stj.khaiman.event.mapper.EventMapper;
import com.stj.khaiman.event.repository.EventRepository;
import com.stj.khaiman.event.service.EventService;
import com.stj.khaiman.user.entity.UserEntity;
import com.stj.khaiman.user.exception.UserErrorCode;
import com.stj.khaiman.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Objects;

@Service
@RequiredArgsConstructor
public class EventServiceImpl implements EventService {

    private final EventMapper eventMapper;
    private final EventRepository eventRepository;
    private final UserRepository userRepository;

    @Override
    @Transactional
    public EventResponse createEvent(Long userId, CreateEventRequest request) {
        UserEntity user = userRepository.findById(userId)
                .orElseThrow(() -> new AppException(UserErrorCode.USER_NOT_FOUND));
        if(user.getCompany() == null){
            throw new AppException(UserErrorCode.COMPANY_REQUIRED);
        }

        EventEntity eventEntity = eventMapper.toEventEntity(request);
        eventEntity.setStatus(EventStatus.DRAFT);
        eventEntity.setCompany(user.getCompany());

        eventRepository.save(eventEntity);

        return eventMapper.toEventResponse(eventEntity);
    }

    @Override
    @Transactional
    public EventResponse updateEvent(Long eventId, Long userId, UpdateEventRequest request){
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

        if (event.getStatus() != EventStatus.DRAFT && event.getStatus() != EventStatus.REJECTED){
            throw new AppException(EventErrorCode.INVALID_EVENT_STATUS);
        }

        eventMapper.updateEvent(request, event);
        return eventMapper.toEventResponse(event);
    }
}
