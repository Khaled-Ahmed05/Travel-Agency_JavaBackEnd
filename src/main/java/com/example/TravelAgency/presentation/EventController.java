package com.example.TravelAgency.presentation;

import com.example.TravelAgency.data.model.Event;
import com.example.TravelAgency.logic.event.IEvent;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.ModelAndView;

import java.util.Collections;
import java.util.List;

@RestController
@RequestMapping("/event")
public class EventController {

    private final IEvent es;

    public EventController(IEvent es) {
        this.es = es;
    }

    @GetMapping("/form")
    public ModelAndView showEventSearchForm() {
        return es.showEventSearchForm();
    }

    @GetMapping("/search")
    public ResponseEntity<List<Event>> searchEvent(@RequestParam String eventName) {
        Event event = es.searchEventByName(eventName);
        if (event != null) {
            return ResponseEntity.ok(Collections.singletonList(event));
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Collections.emptyList());
    }

    @GetMapping("/all")
    public ResponseEntity<List<Event>> getAllEvents() {
        List<Event> events = es.getEvents();
        if (!events.isEmpty()) {
            return ResponseEntity.ok(events);
        }
        return ResponseEntity.status(HttpStatus.NO_CONTENT).body(Collections.emptyList());
    }
}
