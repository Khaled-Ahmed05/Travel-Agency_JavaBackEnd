package com.example.TravelAgency.data.model;

import jakarta.persistence.*;

@Entity
@Table(name = "voyager")
public class Voyager {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String email;
    private String password;
    private String phone;
    private int numOfNotificationsReceived;

    //all info
    public Voyager(Long id, String name, String email, String phone, String password, int numOfNotificationsReceived) {
        this.name = name;
        this.id = id;
        this.email = email;
        this.password = password;
        this.phone = phone;
        this.numOfNotificationsReceived = numOfNotificationsReceived;
    }

    //all but id
    public Voyager(String name, String email, String password, String phone, int numOfNotificationsReceived) {
        this.name = name;
        this.email = email;
        this.password = password;
        this.phone = phone;
        this.numOfNotificationsReceived = numOfNotificationsReceived;
    }

    //all but id and NONS
    public Voyager(String name, String email, String password, String phone) {
        this.name = name;
        this.email = email;
        this.password = password;
        this.phone = phone;
    }

    public Voyager() {
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public int getNumOfNotificationsReceived() {
        return numOfNotificationsReceived;
    }

    public void setNumOfNotificationsReceived(int numOfNotificationsReceived) {
        this.numOfNotificationsReceived = numOfNotificationsReceived;
    }

    public void increaseNumOfNotificationsReceived() {
        numOfNotificationsReceived++;
    }

    public void decreaseNumOfNotificationsReceived() {
        numOfNotificationsReceived--;
    }

    @Override
    public String toString() {
        return "Voyager{" +
                "name='" + name + '\'' +
                ", id='" + id + '\'' +
                ", email='" + email + '\'' +
                ", password='" + password + '\'' +
                ", phone='" + phone + '\'' +
                ", numOfNotificationsReceived=" + numOfNotificationsReceived +
                '}';
    }
}
