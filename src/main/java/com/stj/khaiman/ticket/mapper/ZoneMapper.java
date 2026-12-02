package com.stj.khaiman.ticket.mapper;

import com.stj.khaiman.ticket.dto.request.CreateZoneRequest;
import com.stj.khaiman.ticket.dto.request.UpdateZoneRequest;
import com.stj.khaiman.ticket.dto.response.ZoneResponse;
import com.stj.khaiman.ticket.entity.ZoneEntity;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface ZoneMapper {
    ZoneEntity toZoneEntity(CreateZoneRequest request);

    ZoneResponse toZoneResponse(ZoneEntity entity);

    void updateZone(UpdateZoneRequest request, @MappingTarget ZoneEntity entity);
}
