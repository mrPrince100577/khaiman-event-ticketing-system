package com.stj.khaiman.event.mapper;

import com.stj.khaiman.event.dto.request.CreateEventRequest;
import com.stj.khaiman.event.dto.request.UpdateEventRequest;
import com.stj.khaiman.event.dto.response.EventResponse;
import com.stj.khaiman.event.entity.EventEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface EventMapper {
    EventEntity toEventEntity(CreateEventRequest request);

    EventResponse toEventResponse(EventEntity entity);

    @Mapping(target = "status", ignore = true)
    @Mapping(target = "company", ignore = true)
    @Mapping(target = "isDelete", ignore = true)
    void updateEvent(UpdateEventRequest request, @MappingTarget EventEntity entity);
}
