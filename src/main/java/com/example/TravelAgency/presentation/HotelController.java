package com.example.TravelAgency.presentation;

import com.example.TravelAgency.data.model.Hotel;
import com.example.TravelAgency.logic.hotel.IHotel;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import java.util.Collections;
import java.util.List;

@RestController
@RequestMapping("/hotel")
public class HotelController {

    private final IHotel hs;

    public HotelController(IHotel hs) {
        this.hs = hs;
    }

    @GetMapping("/form")
    public ModelAndView showHotelSearchForm() {
        return hs.showHotelSearchForm();
    }

    @GetMapping("/search")
    @ResponseBody
    public ResponseEntity<List<Hotel>> searchHotel(@RequestParam String hotelName) {
        Hotel hotel = hs.searchHotelByName(hotelName);
        if (hotel != null) {
            return ResponseEntity.ok(Collections.singletonList(hotel));
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Collections.emptyList());
    }

    @GetMapping("/all")
    public ResponseEntity<List<Hotel>> getAllHotels() {
        List<Hotel> hotels = hs.getHotels();
        if (!hotels.isEmpty()) {
            return ResponseEntity.ok(hotels);
        }
        return ResponseEntity.status(HttpStatus.NO_CONTENT).body(Collections.emptyList());
    }
}
