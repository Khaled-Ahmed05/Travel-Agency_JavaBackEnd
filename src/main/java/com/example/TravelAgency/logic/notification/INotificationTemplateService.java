package com.example.TravelAgency.logic.notification;

import com.example.TravelAgency.data.model.NotificationTemplate;

import java.util.Map;

public interface INotificationTemplateService {

    NotificationTemplate getTemplate(String name);

    String applyPlaceholders(NotificationTemplate template, Map<String, String> placeholders);

    String finMostUsedTemplate();
}
