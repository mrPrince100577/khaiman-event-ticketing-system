package com.stj.khaiman.ticket.service;

import com.stj.khaiman.event.entity.EventSessionEntity;
import com.stj.khaiman.ticket.entity.ZoneEntity;
import com.stj.khaiman.ticket.entity.ZoneInventoryEntity;

public interface ZoneInventoryService {
    void createZoneInventory(EventSessionEntity session, ZoneEntity zone);
}
