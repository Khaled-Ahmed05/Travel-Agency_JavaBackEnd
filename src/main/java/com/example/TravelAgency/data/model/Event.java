package com.example.TravelAgency.data.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class Event {
    private int eventId;
    private String name;
    private String location;
    private String date;
    private int ticketPrice;

    @JsonCreator
    public Event(
            @JsonProperty("id") int eventId,
            @JsonProperty("name") String name,
            @JsonProperty("location") String location,
            @JsonProperty("date") String date,
            @JsonProperty("ticketPrice") int ticketPrice) {
        this.eventId = eventId;
        this.name = name;
        this.location = location;
        this.date = date;
        this.ticketPrice = ticketPrice;
    }

    @Override
    public String toString() {
        return "Event{" +
                "eventId=" + eventId +
                ", name='" + name + '\'' +
                ", location='" + location + '\'' +
                ", date=" + date +
                ", ticketPrice=" + ticketPrice +
                '}';
    }

    public int getEventId() {
        return eventId;
    }

    public void setEventId(int eventId) {
        this.eventId = eventId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public int getTicketPrice() {
        return ticketPrice;
    }

    public void setTicketPrice(int ticketPrice) {
        this.ticketPrice = ticketPrice;
    }
}
