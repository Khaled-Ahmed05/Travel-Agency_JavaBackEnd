package com.example.TravelAgency.presentation;

import com.example.TravelAgency.data.model.Booking;
import com.example.TravelAgency.data.model.Event;
import com.example.TravelAgency.logic.booking.IBook;
import com.example.TravelAgency.logic.event.IEvent;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping
public class BookingController {

    private final IBook bs;

    private final IEvent es;

    @Autowired
    public BookingController(IBook bs, IEvent es) {
        this.bs = bs;
        this.es = es;
    }

    @GetMapping("/dashboard")
    public ModelAndView getDashboard(Model model) {
        List<Booking> bookings = bs.getAllBookings();
        model.addAttribute("bookings", bookings);

        List<Event> recommendedEvents = new ArrayList<>();
        for (Booking booking : bookings) {
            recommendedEvents.addAll(es.getEventByLocation(booking.getLocation()));
        }
        model.addAttribute("recommendedEvents", recommendedEvents);

        return new ModelAndView("dashboard");
    }

    @PostMapping("/create")
    public String createBooking(@ModelAttribute Booking booking, Model model) {
        Booking createdBooking = bs.createBooking(booking);
        model.addAttribute("booking", createdBooking);
        return "confirmation";
    }

    @GetMapping("/{id}")
    public String getBookingById(@PathVariable Long id, Model model) {
        Optional<Booking> booking = bs.getBookingById(id);
        if (booking.isPresent()) {
            model.addAttribute("booking", booking.get());
            return "booking-details";
        } else {
            return "redirect:/bookings";
        }
    }

    @DeleteMapping("/{id}")
    public String deleteBooking(@PathVariable Long id) {
        bs.deleteBooking(id);
        return "redirect:/bookings";
    }

    @PostMapping("/confirm")
    public String handleConfirmation(
            @RequestParam("confirm") boolean confirm,
            @RequestParam("bookingId") Long bookingId) {
        if (!confirm) {
            bs.deleteBooking(bookingId);
        }
        return "redirect:/dashboard";
    }
}
