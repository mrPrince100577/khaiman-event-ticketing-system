package com.stj.khaiman.event.repository;

import com.stj.khaiman.event.entity.EventSessionEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EventSessionRepository extends JpaRepository<EventSessionEntity, Long> {

    @Modifying
    @Query(
            """
        UPDATE EventSessionEntity es
        SET es.isDelete = true
        WHERE es.id = :sessionId
        AND es.event.id = :eventId
"""
    )
    void softDelete(Long eventId, Long sessionId);

    @Query(
            """
        SELECT es
        FROM EventSessionEntity es
        WHERE es.event.id = :eventId
        AND es.isDelete = false
"""
    )
    List<EventSessionEntity> findByEventIdAndIsDeleteFalse(Long eventId);

    @Query(
            """
    SELECT COUNT(es) > 0
    FROM EventSessionEntity es
    WHERE lower(es.name) = lower(:sessionName)
    AND es.event.id = :eventId
    AND es.isDelete = false
"""
    )
    boolean existByEventSessionName(String sessionName, Long eventId);
}
