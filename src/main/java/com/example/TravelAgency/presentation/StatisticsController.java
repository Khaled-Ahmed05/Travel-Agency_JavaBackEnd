package com.example.TravelAgency.presentation;

import com.example.TravelAgency.logic.notification.INotificationStatisticsService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
@RequestMapping("/statistics")
public class StatisticsController {

    private final INotificationStatisticsService nss;

    public StatisticsController(INotificationStatisticsService nss) {
        this.nss = nss;
    }

    @GetMapping("/form")
    public ModelAndView showStatisticsForm() {
        return nss.showStatisticsForm();
    }

    @PostMapping("/form")
    public ModelAndView loadStatistics() {
        ModelAndView modelAndView = new ModelAndView("statistics");

        long successfulNotifications = nss.countSuccessfulNotifications();
        long failedNotifications = nss.countFailedNotifications();
        String mostUsedTemplate = nss.getMostUsedTemplate();
        String mostNotifiedEmail = nss.getMostEmailNotified();

        modelAndView.addObject("successCount", successfulNotifications);
        modelAndView.addObject("failureCount", failedNotifications);
        modelAndView.addObject("mostUsedTemplate", mostUsedTemplate);
        modelAndView.addObject("mostNotifiedEmail", mostNotifiedEmail);

        return modelAndView;
    }
}
