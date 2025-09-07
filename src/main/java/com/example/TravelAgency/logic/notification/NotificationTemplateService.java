package com.example.TravelAgency.logic.notification;

import com.example.TravelAgency.data.model.NotificationTemplate;
import com.example.TravelAgency.data.repo.NotificationTemplateRepo;
import jakarta.annotation.PostConstruct;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Map;

@Service
public class NotificationTemplateService implements INotificationTemplateService {

    private final NotificationTemplateRepo tr;

    private final EntityManager entityManager;

    public NotificationTemplateService(NotificationTemplateRepo tr, EntityManager entityManager) {
        this.tr = tr;
        this.entityManager = entityManager;
    }

    @PostConstruct
    @Transactional
    public void initializeNotificationTemplates() {
        String checkQuery = "SELECT COUNT(*) FROM notification_template";
        Query query = entityManager.createNativeQuery(checkQuery);
        long count = ((Number) query.getSingleResult()).longValue();

        if (count == 0) {
            tr.initializeNotificationTemplates();
        }
    }

    public NotificationTemplate getTemplate(String name) {
        return tr.findByName(name);
    }

    public String applyPlaceholders(NotificationTemplate template, Map<String, String> placeholders) {
        String content = template.getContent();
        for (Map.Entry<String, String> entry : placeholders.entrySet()) {
            content = content.replace("{" + entry.getKey() + "}", entry.getValue());
        }
        return content;
    }

    public String finMostUsedTemplate() {
        return tr.findMostUsedTemplate();
    }
}
