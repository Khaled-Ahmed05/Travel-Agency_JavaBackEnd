package com.example.TravelAgency.logic.hotel;

import com.example.TravelAgency.data.model.Hotel;
import com.example.TravelAgency.data.model.Room;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;
import org.springframework.web.servlet.ModelAndView;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@Service
public class HotelService implements IHotel {

    private List<Hotel> hotels = new ArrayList<>();

    public HotelService() {
        loadHotelData();
    }

    private void loadHotelData() {
        ObjectMapper objectMapper = new ObjectMapper();

        try {
            File jsonFile = new File("src/main/resources/data/hotels.json");

            hotels = objectMapper.readValue(jsonFile, objectMapper.getTypeFactory().constructCollectionType(List.class, Hotel.class));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public ModelAndView showHotelSearchForm() {
        return new ModelAndView("searchHotel");
    }

    public Hotel searchHotelByName(String hotelName) {
        for (Hotel hotel : hotels) {
            if (hotel.getName().contains(hotelName.toLowerCase())) {
                return hotel;
            }
        }
        return null;
    }

    public List<Hotel> getHotels() {
        return hotels;
    }

    public Hotel getHotelById(int hotelId) {
        return hotels.stream()
                .filter(hotel -> hotel.getHotelId() == (hotelId))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Hotel not found"));
    }

    public Room getRoomById(int roomId) {
        for (Hotel hotel : hotels) {
            for (Room room : hotel.getRooms()) {
                if (room.getId() == (roomId)) {
                    return room;
                }
            }
        }
        throw new RuntimeException("Room not found");
    }
}
