package com.shop.order.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.shop.order.Entity.Seat;
import com.shop.order.Repository.SeatRepository;


import java.util.Optional;

@Service
public class SeatService {

    @Autowired
    private SeatRepository seatRepository;

    // Method to save a seat
    public Seat saveSeat(Seat seat) {
        return seatRepository.save(seat);
    }

    // Method to find a seat by its ID
    public Seat findSeatById(Long id) {
        return seatRepository.findById(id).orElse(null);
    }

    // Method to find all seats
    public Iterable<Seat> findAllSeats() {
        return seatRepository.findAll();
    }

    // Method to update seat details
    public Seat updateSeat(Seat seat) {
        if (seatRepository.existsById(seat.getId())) {
            return seatRepository.save(seat);
        } else {
            return null;
        }
    }

    // Method to delete a seat by its ID
    public void deleteSeat(Long id) {
        seatRepository.deleteById(id);
    }

    // Method to check if a seat is available
    public boolean isSeatAvailable(Long id) {
        Optional<Seat> seat = seatRepository.findById(id);
        return seat.map(Seat::isSelected).orElse(false);
    }


    // Additional methods related to seat logic can be added here
}
