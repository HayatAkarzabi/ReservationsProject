package com.example.reservationsproject.services;

import com.example.reservationsproject.entities.Reservation;
import com.example.reservationsproject.entities.Resource;
import com.example.reservationsproject.entities.User;
import com.example.reservationsproject.repository.ReservationRepository;
import com.example.reservationsproject.repository.ResourceRepository;
import com.example.reservationsproject.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ReservationService {

    @Autowired
    private ReservationRepository reservationRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ResourceRepository resourceRepository;

    @Transactional
    public Reservation createReservation(Long userId,
                                         Long resourceId,
                                         LocalDateTime start,
                                         LocalDateTime end) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Resource resource = resourceRepository.findById(resourceId)
                .orElseThrow(() -> new RuntimeException("Resource not found"));

        if (start.isAfter(end) || start.isEqual(end)) {
            throw new RuntimeException("Invalid time range");
        }

        List<Reservation> conflicts =
                reservationRepository.findConflictingReservation(resource, start, end);

        if (!conflicts.isEmpty()) {
            throw new RuntimeException("Resource already reserved in this time range");
        }

        Reservation reservation = new Reservation(user, resource, start, end);

        return reservationRepository.save(reservation);
    }

    public List<Reservation> getReservations() {
        return reservationRepository.findAll();
    }

    public boolean isReservationAvailable(Long resourceId,
                                          LocalDateTime start,
                                          LocalDateTime end) {

        Resource resource = resourceRepository.findById(resourceId)
                .orElseThrow(() -> new RuntimeException("Resource not found"));

        List<Reservation> conflicts =
                reservationRepository.findConflictingReservation(resource, start, end);

        return conflicts.isEmpty();
    }

    public Reservation getReservationById(long id) {
        return reservationRepository.findById(id).orElseThrow(() -> new RuntimeException("Reservation not found"));
    }
}
