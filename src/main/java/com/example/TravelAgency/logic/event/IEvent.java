package com.example.TravelAgency.logic.event;

import com.example.TravelAgency.data.model.Event;
import org.springframework.web.servlet.ModelAndView;

import java.util.List;

public interface IEvent {

    ModelAndView showEventSearchForm();

    Event searchEventByName(String eventName);

    List<Event> getEvents();

    Event getEventById(int eventId);

    List<Event> getEventByLocation(String location);
}
