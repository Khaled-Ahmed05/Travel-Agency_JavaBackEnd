package com.example.TravelAgency.data.repo;

import com.example.TravelAgency.data.model.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookingRepo extends JpaRepository<Booking, Long> {
    List<Booking> findByVoyagerId(Long userId);
}
