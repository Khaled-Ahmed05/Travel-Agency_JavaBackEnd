package com.example.TravelAgency.logic.notification;

import com.example.TravelAgency.data.model.Notification;
import com.example.TravelAgency.data.repo.NotificationRepo;
import com.example.TravelAgency.data.repo.NotificationTemplateRepo;
import com.example.TravelAgency.logic.voyager.IVoyager;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class NotificationSenderService implements INotificationSenderService {

    private final NotificationRepo nr;

    private final NotificationTemplateRepo ntr;

    private final JavaMailSender mailSender;

    private final IVoyager vs;

    public NotificationSenderService(NotificationRepo nr, NotificationTemplateRepo ntr, JavaMailSender mailSender, IVoyager vs) {
        this.nr = nr;
        this.ntr = ntr;
        this.mailSender = mailSender;
        this.vs = vs;
    }

    public void sendQueuedNotifications() {
        List<Notification> queuedNotifications = nr.findByStatus("QUEUED");

        for (Notification notification : queuedNotifications) {
            try {
                sendNotification(notification);
                notification.setStatus("SUCCESS");
            } catch (Exception e) {
                notification.setStatus("FAILED");
                e.printStackTrace();
            }

            nr.save(notification);
        }
    }

    @Transactional
    public void sendNotification(Notification notification) throws Exception {
        if (notification.getRecipientEmail() == null) {
            throw new Exception("Recipient email is missing");
        }

        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(notification.getRecipientEmail());
        message.setSubject("Travel Agency: " + notification.getTemplate());
        message.setText(notification.getContent());

        vs.increaseNONR(notification.getRecipientEmail());
        ntr.incrementUseCount(notification.getTemplate());

        mailSender.send(message);
    }
}
