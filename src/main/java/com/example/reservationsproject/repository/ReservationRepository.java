package com.example.reservationsproject.repository;

import com.example.reservationsproject.entities.Reservation;
import com.example.reservationsproject.entities.Resource;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface ReservationRepository extends JpaRepository<Reservation, Long> {
    @Query("""
    SELECT r FROM Reservation r
    WHERE r.resource = :resource
    AND r.startTime < :end
    AND r.endTime > :start
""")
    List<Reservation> findConflictingReservation(
            @Param("resource") Resource resource,
            @Param("start") LocalDateTime start,
            @Param("end") LocalDateTime end
    );
}
