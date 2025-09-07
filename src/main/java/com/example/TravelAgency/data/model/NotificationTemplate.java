package com.example.TravelAgency.data.model;

import jakarta.persistence.*;

@Entity
@Table(name = "notification_template")
public class NotificationTemplate {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String content;

    @Column(nullable = false, unique = true)
    private String name;

    @Column(nullable = false)
    private String subject;

    @Column(nullable = false)
    private int useCount;

    public NotificationTemplate(Long id, String content, String name, String subject, int useCount) {
        this.id = id;
        this.content = content;
        this.name = name;
        this.subject = subject;
        this.useCount = useCount;
    }

    public NotificationTemplate(String content, String name, String subject, int useCount) {
        this.content = content;
        this.name = name;
        this.subject = subject;
        this.useCount = useCount;
    }

    public NotificationTemplate() {
    }

    @Override
    public String toString() {
        return "NotificationTemplate{" +
                "id=" + id +
                ", content='" + content + '\'' +
                ", name='" + name + '\'' +
                ", subject='" + subject + '\'' +
                ", use count='" + useCount + '\'' +
                '}';
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public int getUseCount() {
        return useCount;
    }

    public void setUseCount(int useCount) {
        this.useCount = useCount;
    }
}
