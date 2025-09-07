package com.example.TravelAgency.logic.notification;

import com.example.TravelAgency.data.repo.NotificationRepo;
import com.example.TravelAgency.logic.voyager.IVoyager;
import org.springframework.stereotype.Service;
import org.springframework.web.servlet.ModelAndView;

@Service
public class NotificationStatisticsService implements INotificationStatisticsService {

    private final NotificationRepo nr;

    private final IVoyager vs;

    private final INotificationTemplateService nts;

    public NotificationStatisticsService(NotificationRepo nr, IVoyager vs, INotificationTemplateService nts) {
        this.nr = nr;
        this.vs = vs;
        this.nts = nts;
    }

    public ModelAndView showStatisticsForm() {
        return new ModelAndView("statistics");
    }

    public long countSuccessfulNotifications() {
        return nr.findByStatus("SUCCESS").size();
    }

    public long countFailedNotifications() {
        return nr.findByStatus("FAILED").size();
    }

    public String getMostEmailNotified() {
        return vs.findMostNotifiedEmail();
    }

    public String getMostUsedTemplate() {
        return nts.finMostUsedTemplate();
    }
}
