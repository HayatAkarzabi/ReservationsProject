package com.example.reservationsproject.config;

import com.example.reservationsproject.entities.Resource;
import com.example.reservationsproject.entities.User;
import com.example.reservationsproject.repository.ResourceRepository;
import com.example.reservationsproject.repository.UserRepository;
import com.example.reservationsproject.services.ReservationService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDateTime;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initData(
            UserRepository userRepository,
            ResourceRepository resourceRepository,
            ReservationService reservationService
    ) {
        return args -> {

            // Création des utilisateurs
            User user1 = userRepository.save(
                    new User("Hayat", "hayat@gmail.com")
            );

            User user2 = userRepository.save(
                    new User("Chaimaa", "chaimaa@gmail.com")
            );

            // Création des ressources
            Resource room1 = resourceRepository.save(
                    new Resource("Salle A", "Salle réunion", true)
            );

            Resource room2 = resourceRepository.save(
                    new Resource("Salle B", "Salle conférence", true)
            );

            // Création réservation
            LocalDateTime start = LocalDateTime.now().plusHours(1);
            LocalDateTime end = start.plusHours(2);

            reservationService.createReservation(
                    user1.getId(),
                    room1.getId(),
                    start,
                    end
            );

            // Test conflit
            try {
                reservationService.createReservation(
                        user2.getId(),
                        room1.getId(),
                        start.plusMinutes(30),
                        end.plusHours(1)
                );
            } catch (Exception e) {
                System.out.println("Conflit détecté correctement !");
            }

        };
    }
}
