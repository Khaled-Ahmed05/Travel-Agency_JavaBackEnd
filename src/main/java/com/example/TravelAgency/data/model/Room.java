package com.example.TravelAgency.data.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

public class Room {

    private int id;
    private String type;
    private boolean available;
    private int pricePerNight;
    private int hotelId;

    @JsonCreator
    public Room(
            @JsonProperty("roomId") int id,
            @JsonProperty("type") String type,
            @JsonProperty("available") boolean available,
            @JsonProperty("price") int price,
            @JsonProperty("hotelId") int hotelId) {
        this.id = id;
        this.type = type;
        this.available = available;
        this.pricePerNight = price;
        this.hotelId = hotelId;
    }

    @Override
    public String toString() {
        return "Room{" +
                "id=" + id +
                ", type='" + type + '\'' +
                ", available=" + available +
                ", pricePerNight=" + pricePerNight +
                ", hotelId=" + hotelId +
                '}';
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public int getPricePerNight() {
        return pricePerNight;
    }

    public void setPricePerNight(int pricePerNight) {
        this.pricePerNight = pricePerNight;
    }
}
