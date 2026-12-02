package com.stj.khaiman.event.mapper;

import com.stj.khaiman.event.dto.request.CreateEventSessionRequest;
import com.stj.khaiman.event.dto.request.UpdateEventSessionRequest;
import com.stj.khaiman.event.dto.response.EventSessionResponse;
import com.stj.khaiman.event.entity.EventSessionEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface EventSessionMapper {
    EventSessionEntity toEventSessionEntity(CreateEventSessionRequest request);

    EventSessionResponse toEventSessionResponse(EventSessionEntity entity);

    @Mapping(target = "sessionStatus", ignore = true)
    @Mapping(target = "event", ignore = true)
    @Mapping(target = "isDelete", ignore = true)
    void updateEvent(UpdateEventSessionRequest request, @MappingTarget EventSessionEntity entity);
}
