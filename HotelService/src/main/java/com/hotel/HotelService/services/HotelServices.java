package com.hotel.HotelService.services;

import com.hotel.HotelService.entites.Hotel;
import java.util.List;

public interface HotelServices {

    Hotel create(Hotel hotel);

    List<Hotel> getAll();

    Hotel get(String id);

    void delete(String id);

    Hotel update(String id, Hotel hotel);
}
