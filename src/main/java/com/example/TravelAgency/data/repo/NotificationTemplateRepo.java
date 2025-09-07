package com.example.TravelAgency.data.repo;

import com.example.TravelAgency.data.model.NotificationTemplate;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
public interface NotificationTemplateRepo extends JpaRepository<NotificationTemplate, Long> {
    NotificationTemplate findByName(String name);

    @Modifying
    @Transactional
    @Query("UPDATE NotificationTemplate nt SET nt.useCount = nt.useCount + 1 WHERE nt.name = :name")
    void incrementUseCount(@Param("name") String name);

    @Modifying
    @Transactional
    @Query(value = "INSERT INTO notification_template (id, use_count, name, subject, content) VALUES "
            + "(1, 0, 'Registration Confirmation', 'Welcome, {username}!', 'Hello {username}, your registration is complete.'),"
            + "(2, 0, 'Forgot Password', 'Reset Your Password', 'Hello {username}, we received a request that you forgot your password, here it is {password}'),"
            + "(3, 0, 'Booking Confirmation', 'Your Booking is Confirmed', 'Dear {username}, your booking for {bookingName} has been confirmed. Thank you for choosing our service.');", nativeQuery = true)
    void initializeNotificationTemplates();

    @Query(value = """
        SELECT name
                FROM notification_template
                WHERE use_count = (SELECT MAX(use_count) FROM notification_template)
                ORDER BY name
                LIMIT 1;
         
    """, nativeQuery = true)
    String findMostUsedTemplate();
}
