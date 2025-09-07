package com.example.TravelAgency.logic.notification;

import com.example.TravelAgency.data.model.Notification;

public interface INotificationQueueService {

    Notification queueNotification(String recipientEmail, String template, String content);
}
