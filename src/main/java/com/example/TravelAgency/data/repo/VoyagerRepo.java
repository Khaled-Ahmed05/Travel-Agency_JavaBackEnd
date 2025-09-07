package com.example.TravelAgency.data.repo;

import com.example.TravelAgency.data.model.Voyager;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Repository
public interface VoyagerRepo extends JpaRepository<Voyager, Long> {

    Optional<Voyager> findByEmail(String email);

    @Modifying
    @Transactional
    @Query("UPDATE Voyager u SET u.numOfNotificationsReceived = u.numOfNotificationsReceived + 1 WHERE u.email = :email")
    void incrementNotificationCount(@Param("email") String email);

    @Query(value = """
        SELECT email
                FROM voyager
                WHERE num_of_notifications_received = (SELECT MAX(num_of_notifications_received) FROM voyager)
                ORDER BY email
                LIMIT 1;
                
    """, nativeQuery = true)
    String findMostNotifiedEmail();
}
