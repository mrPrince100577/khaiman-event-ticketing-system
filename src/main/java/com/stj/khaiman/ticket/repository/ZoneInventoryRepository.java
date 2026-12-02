package com.stj.khaiman.ticket.repository;

import com.stj.khaiman.ticket.entity.ZoneInventoryEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ZoneInventoryRepository extends JpaRepository<ZoneInventoryEntity, Long> {
}
