package com.example.TravelAgency.logic.booking;

import com.example.TravelAgency.data.model.Booking;
import com.example.TravelAgency.data.repo.BookingRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BookingService implements IBook{

    private final BookingRepo br;

    @Autowired
    public BookingService(BookingRepo br) {
        this.br = br;
    }

    public Booking createBooking(Booking booking) {
        return br.save(booking);
    }

    public List<Booking> getAllBookings() {
        List<Booking> bookings = br.findAll();
        System.out.println("Bookings retrieved: " + bookings.size());
        return bookings;
    }

    public Optional<Booking> getBookingById(Long id) {
        return br.findById(id);
    }

    public void deleteBooking(Long id) {
        br.deleteById(id);
    }
}
