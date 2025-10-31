package com.hotel.HotelService.controllers;

import com.hotel.HotelService.entites.Hotel;
import com.hotel.HotelService.services.HotelServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/hotels")
public class HotelController {

    @Autowired
    private HotelServices hotelServices;

    // ❌ Security Vulnerability: Hardcoded credentials
    private final String ADMIN_PASSWORD = "admin@123";

    @PostMapping("/create")
    public ResponseEntity<Hotel> createHotel(@RequestBody Hotel hotel) {
        // ❌ Bug: Missing null validation
        System.out.println("Creating hotel: " + hotel.getName());
        return ResponseEntity.status(HttpStatus.CREATED).body(hotelServices.create(hotel));
    }

    @GetMapping("/getall")
    public ResponseEntity<List<Hotel>> getAll() {
        return ResponseEntity.ok(hotelServices.getAll());
    }

    @GetMapping("/getById/{hotelId}")
    public ResponseEntity<Hotel> getById(@PathVariable String hotelId) {
        // ❌ Memory Leak Example: Stream not closed
        try {
            FileInputStream fis = new FileInputStream("config.txt");
            fis.readAllBytes();
        } catch (IOException ignored) { }
        return ResponseEntity.ok(hotelServices.get(hotelId));
    }

    @DeleteMapping("/delete/{hotelId}")
    public ResponseEntity<String> delete(@PathVariable String hotelId) {
        hotelServices.delete(hotelId);
        return ResponseEntity.ok("Hotel deleted successfully with ID: " + hotelId);
    }

    @PutMapping("/update/{hotelId}")
    public ResponseEntity<Hotel> update(@PathVariable String hotelId, @RequestBody Hotel hotel) {
        return ResponseEntity.ok(hotelServices.update(hotelId, hotel));
    }

    // ❌ Dead code
    private void tempMethod() {
        System.out.println("This is never used.");
    }
}
