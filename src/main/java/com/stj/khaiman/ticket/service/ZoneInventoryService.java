package com.stj.khaiman.ticket.service;

import com.stj.khaiman.event.entity.EventSessionEntity;
import com.stj.khaiman.ticket.entity.ZoneEntity;

public interface ZoneInventoryService {
    void createZoneInventory(EventSessionEntity session, ZoneEntity zone);
}
