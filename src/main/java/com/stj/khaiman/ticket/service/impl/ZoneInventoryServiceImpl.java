package com.stj.khaiman.ticket.service.impl;

import com.stj.khaiman.event.entity.EventSessionEntity;
import com.stj.khaiman.ticket.entity.ZoneEntity;
import com.stj.khaiman.ticket.entity.ZoneInventoryEntity;
import com.stj.khaiman.ticket.repository.ZoneInventoryRepository;
import com.stj.khaiman.ticket.service.ZoneInventoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ZoneInventoryServiceImpl implements ZoneInventoryService {

    private final ZoneInventoryRepository zoneInventoryRepository;

    @Override
    public void createZoneInventory(EventSessionEntity session, ZoneEntity zone) {

        ZoneInventoryEntity zoneInventory = ZoneInventoryEntity.builder()
                .eventSession(session)
                .zone(zone)
                .capacity(zone.getDefaultCapacity())
                .availableQuantity(zone.getDefaultCapacity())
                .build();

        zoneInventoryRepository.save(zoneInventory);
    }
}
