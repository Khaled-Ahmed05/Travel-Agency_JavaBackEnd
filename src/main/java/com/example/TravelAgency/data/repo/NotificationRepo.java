package com.example.TravelAgency.data.repo;

import com.example.TravelAgency.data.model.Notification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface NotificationRepo extends JpaRepository<Notification, Long> {
    List<Notification> findByStatus(String status);

    List<Notification> findByRecipientEmail(String recipientEmail);

    @Query("SELECT n FROM Notification n WHERE n.status = 'QUEUED'")
    List<Notification> findPendingNotifications();
}
