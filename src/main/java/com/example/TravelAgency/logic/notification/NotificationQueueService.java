package com.example.TravelAgency.logic.notification;

import com.example.TravelAgency.data.model.Notification;
import com.example.TravelAgency.data.repo.NotificationRepo;
import org.springframework.stereotype.Service;

@Service
public class NotificationQueueService implements INotificationQueueService {

    private final NotificationRepo nr;

    public NotificationQueueService(NotificationRepo nr) {
        this.nr = nr;
    }

    public Notification queueNotification(String recipientEmail, String template, String content) {
        Notification notification = new Notification();
        notification.setRecipientEmail(recipientEmail);
        notification.setTemplate(template);
        notification.setContent(content);
        notification.setStatus("QUEUED");
        return nr.save(notification);
    }
}
