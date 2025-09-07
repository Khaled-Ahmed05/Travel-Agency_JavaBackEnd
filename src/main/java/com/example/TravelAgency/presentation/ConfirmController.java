package com.example.TravelAgency.presentation;

import com.example.TravelAgency.data.model.*;
import com.example.TravelAgency.logic.booking.IBook;
import com.example.TravelAgency.logic.event.IEvent;
import com.example.TravelAgency.logic.hotel.IHotel;
import com.example.TravelAgency.logic.notification.INotificationQueueService;
import com.example.TravelAgency.logic.notification.INotificationSenderService;
import com.example.TravelAgency.logic.notification.INotificationTemplateService;
import com.example.TravelAgency.logic.voyager.IVoyager;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.view.RedirectView;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Controller
public class ConfirmController {

    private final IHotel hs;

    private final IBook bs;

    private final IVoyager vs;

    private final IEvent es;

    private final INotificationQueueService nqs;

    private final INotificationTemplateService nts;

    private final INotificationSenderService nss;

    Room room1;
    Hotel hotel1;
    Event event1;

    public ConfirmController(IHotel hs, IBook bs, IVoyager vs, IEvent es, INotificationQueueService nqs, INotificationTemplateService nts, INotificationSenderService nss) {
        this.hs = hs;
        this.bs = bs;
        this.vs = vs;
        this.es = es;
        this.nqs = nqs;
        this.nts = nts;
        this.nss = nss;
    }

    @GetMapping("/confirmRoomBooking/{roomId}/{hotelId}")
    public ModelAndView confirmRoomBooking(@PathVariable("roomId") int roomId,
                                           @PathVariable("hotelId") int hotelId,
                                           Model model) {

        Room room = hs.getRoomById(roomId);
        Hotel hotel = hs.getHotelById(hotelId);
        room1 = room;
        hotel1 = hotel;

        model.addAttribute("room", room);
        model.addAttribute("hotel", hotel);

        return new ModelAndView("confirmRoomBooking");
    }

    @PostMapping("/confirmRoomBooking")
    public RedirectView handleRoomBookingConfirmation(@RequestParam("confirm") String confirm) {
        Room room = room1;
        Hotel hotel = hotel1;

        Optional<Voyager> voyager = vs.getUserById();

        if ("yes".equals(confirm)) {
            Booking booking = new Booking();
            booking.setVoyagerId(voyager.get().getId());
            booking.setName(hotel.getName());
            booking.setLocation(hotel.getLocation());
            booking.setType_date(room.getType());
            booking.setPrice(room.getPricePerNight());

            bs.createBooking(booking);

            NotificationTemplate template = nts.getTemplate("Booking Confirmation");
            if (template != null) {
                Map<String, String> placeholders = new HashMap<>();
                placeholders.put("username", voyager.get().getName());
                placeholders.put("bookingName", booking.getName());

                String content = nts.applyPlaceholders(template, placeholders);

                nqs.queueNotification(voyager.get().getEmail(), template.getName(), content);
                nss.sendQueuedNotifications();
            }

            return new RedirectView("http://localhost:8080/dashboard");
        } else {
            return new RedirectView("http://localhost:8080/dashboard");
        }
    }

    @GetMapping("/confirmEventBooking/{eventId}")
    public ModelAndView confirmEventBooking(@PathVariable("eventId") int eventId, Model model) {
        Event event = es.getEventById(eventId);
        event1 = event;

        model.addAttribute("event", event);

        return new ModelAndView("confirmEventBooking");
    }

    @PostMapping("/confirmEventBooking")
    public RedirectView handleEventBookingConfirmation(@RequestParam("confirm") String confirm) {
        Event event = event1;

        Optional<Voyager> voyager = vs.getUserById();

        if ("yes".equals(confirm)) {
            Booking booking = new Booking();
            booking.setVoyagerId(voyager.get().getId());
            booking.setName(event.getName());
            booking.setLocation(event.getLocation());
            booking.setType_date(event.getDate());
            booking.setPrice(event.getTicketPrice());

            bs.createBooking(booking);

            NotificationTemplate template = nts.getTemplate("Booking Confirmation");
            if (template != null) {
                Map<String, String> placeholders = new HashMap<>();
                placeholders.put("username", voyager.get().getName());
                placeholders.put("bookingName", booking.getName());

                // Apply placeholders to template content
                String content = nts.applyPlaceholders(template, placeholders);

                // Queue the notification
                nqs.queueNotification(voyager.get().getEmail(), template.getName(), content);
                nss.sendQueuedNotifications();
            }

            return new RedirectView("http://localhost:8080/dashboard");
        } else {
            return new RedirectView("http://localhost:8080/dashboard");
        }
    }
}
