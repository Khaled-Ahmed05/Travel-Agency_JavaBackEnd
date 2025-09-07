package com.example.TravelAgency.logic.event;

import com.example.TravelAgency.data.model.Event;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;
import org.springframework.web.servlet.ModelAndView;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class EventService implements IEvent {

    private List<Event> events = new ArrayList<>();

    public EventService() {
        loadEventData();
    }

    private void loadEventData() {
        ObjectMapper objectMapper = new ObjectMapper();

        try {
            File jsonFile = new File("src/main/resources/data/events.json");

            events = objectMapper.readValue(jsonFile, objectMapper.getTypeFactory().constructCollectionType(List.class, Event.class));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public ModelAndView showEventSearchForm() {
        return new ModelAndView("searchEvent");
    }

    public Event searchEventByName(String eventName) {
        for (Event event : events) {
            if (event.getName().contains(eventName.toLowerCase())) {
                return event;
            }
        }
        return null;
    }

    public List<Event> getEvents() {
        return events;
    }

    public Event getEventById(int eventId) {
        return events.stream()
                .filter(event -> event.getEventId() == (eventId))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Hotel not found"));
    }

    public List<Event> getEventByLocation(String location) {
        return events.stream()
                .filter(event -> event.getLocation().equalsIgnoreCase(location))
                .collect(Collectors.toList());
    }
}
