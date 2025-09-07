package com.example.TravelAgency.logic.notification;

import org.springframework.web.servlet.ModelAndView;

public interface INotificationStatisticsService {

    ModelAndView showStatisticsForm();

    long countSuccessfulNotifications();

    long countFailedNotifications();

    String getMostEmailNotified();

    String getMostUsedTemplate();
}
