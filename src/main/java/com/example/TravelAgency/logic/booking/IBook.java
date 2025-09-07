package com.example.TravelAgency.logic.booking;

import com.example.TravelAgency.data.model.Booking;

import java.util.List;
import java.util.Optional;

public interface IBook {

    Booking createBooking(Booking booking);

    List<Booking> getAllBookings();

    Optional<Booking> getBookingById(Long id);

    void deleteBooking(Long id);
}
