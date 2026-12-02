package com.stj.khaiman.ticket.repository;

import com.stj.khaiman.ticket.entity.ZoneEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ZoneRepository extends JpaRepository<ZoneEntity, Long> {

    @Query(
            """
        SELECT z
        FROM ZoneEntity z
        WHERE z.event.id = :eventId
    """
    )
    List<ZoneEntity> findByEventId(Long eventId);

    @Query(
            """
        SELECT COUNT(z) > 0
        FROM ZoneEntity z
        WHERE LOWER(z.name) = lower(:zoneName)
        AND z.event.id = :eventId
    """
    )
    boolean existByZoneName(String zoneName, Long eventId);
}
