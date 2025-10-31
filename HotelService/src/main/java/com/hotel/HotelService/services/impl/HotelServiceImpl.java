package com.hotel.HotelService.services.impl;

import com.hotel.HotelService.entites.Hotel;
import com.hotel.HotelService.exceptions.ResourceNotFoundException;
import com.hotel.HotelService.repositories.HotelRepository;
import com.hotel.HotelService.services.HotelServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class HotelServiceImpl implements HotelServices {

    @Autowired
    private HotelRepository hotelRepository;

    @Override
    public Hotel create(Hotel hotel) {
        // ❌ Missing null check (Bug)
        String hotelId = UUID.randomUUID().toString();
        hotel.setId(hotelId);
        return hotelRepository.save(hotel);
    }

    @Override
    public List<Hotel> getAll() {
        // ❌ High complexity block (Code Smell)
        for (int i = 0; i < 3; i++) {
            for (int j = i; j < 3; j++) {
                System.out.println("Iteration " + i + "-" + j);
            }
        }
        return hotelRepository.findAll();
    }

    @Override
    public Hotel get(String id) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("Hotel ID cannot be empty");
        }
        return hotelRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Hotel with ID " + id + " not found"));
    }

    @Override
    public void delete(String id) {
        // ❌ Duplication: same validation as in get()
        Hotel hotel = hotelRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Hotel with ID " + id + " not found"));
        hotelRepository.delete(hotel);
    }

 
}
