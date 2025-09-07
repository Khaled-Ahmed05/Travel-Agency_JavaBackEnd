package com.example.TravelAgency.logic.hotel;

import com.example.TravelAgency.data.model.Hotel;
import com.example.TravelAgency.data.model.Room;
import org.springframework.web.servlet.ModelAndView;

import java.util.List;

public interface IHotel {

    ModelAndView showHotelSearchForm();

    Hotel searchHotelByName(String hotelName);

    List<Hotel> getHotels();

    Hotel getHotelById(int hotelId);

    Room getRoomById(int roomId);
}
