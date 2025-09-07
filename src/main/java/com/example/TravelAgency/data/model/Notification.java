package com.example.TravelAgency.data.model;

import jakarta.persistence.*;

@Entity
@Table(name = "notification")
public class Notification {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String recipientEmail;

    private String template;

    @Column(columnDefinition = "TEXT")
    private String content;

    private String status;

    public Notification(Long id, String recipientEmail, String template, String content, String status) {
        this.id = id;
        this.recipientEmail = recipientEmail;
        this.template = template;
        this.content = content;
        this.status = status;
    }

    public Notification(String recipientEmail, String template, String content, String status) {
        this.recipientEmail = recipientEmail;
        this.template = template;
        this.content = content;
        this.status = status;
    }

    public Notification() {
    }

    @Override
    public String toString() {
        return "Notification{" +
                "id=" + id +
                ", recipientEmail='" + recipientEmail + '\'' +
                ", template=" + template +
                ", content='" + content + '\'' +
                ", status=" + status +
                '}';
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getRecipientEmail() {
        return recipientEmail;
    }

    public void setRecipientEmail(String recipientEmail) {
        this.recipientEmail = recipientEmail;
    }

    public String getTemplate() {
        return template;
    }

    public void setTemplate(String template) {
        this.template = template;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
