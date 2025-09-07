package com.example.TravelAgency.data.model;

import jakarta.persistence.*;

@Entity
@Table(name = "booking")
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long voyagerId;

    private String name;

    private String location;

    private String type_date;

    private int price;

    public Booking(Long id, Long voyagerId, String name, String location, String type_date, int price) {
        this.id = id;
        this.voyagerId = voyagerId;
        this.name = name;
        this.location = location;
        this.type_date = type_date;
        this.price = price;
    }

    public Booking(Long voyagerId, String name, String location, String type_date, int price) {
        this.voyagerId = voyagerId;
        this.name = name;
        this.location = location;
        this.type_date = type_date;
        this.price = price;
    }

    public Booking(String name, String location, String type_date, int price) {
        this.name = name;
        this.location = location;
        this.type_date = type_date;
        this.price = price;
    }

    public Booking() {
    }

    @Override
    public String toString() {
        return "Booking{" +
                "id=" + id +
                ", voyagerId=" + voyagerId +
                ", hotelName='" + name + '\'' +
                ", hotelLocation='" + location + '\'' +
                ", roomType='" + type_date + '\'' +
                ", roomPrice=" + price +
                '}';
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getVoyagerId() {
        return voyagerId;
    }

    public void setVoyagerId(Long voyagerId) {
        this.voyagerId = voyagerId;
    }

    public String getName() {
        return name;
    }

    public void setName(String hotelName) {
        this.name = hotelName;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String hotelLocation) {
        this.location = hotelLocation;
    }

    public String getType_date() {
        return type_date;
    }

    public void setType_date(String roomType) {
        this.type_date = roomType;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int roomPrice) {
        this.price = roomPrice;
    }
}