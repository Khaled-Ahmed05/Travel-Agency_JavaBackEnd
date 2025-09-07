package com.example.TravelAgency.logic.notification;

import com.example.TravelAgency.data.model.Notification;

public interface INotificationSenderService {

    void sendQueuedNotifications();

    void sendNotification(Notification notification) throws Exception;
}
