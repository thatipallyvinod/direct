package com.shop.order.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.shop.order.Entity.BookingDetails;
import com.shop.order.Repository.BookingRepository;


@Service
public class BookingService {

    @Autowired
    private BookingRepository bookingRepository;

    // Method to save booking details
    public BookingDetails saveBooking(BookingDetails bookingDetails) {
        return bookingRepository.save(bookingDetails);
    }

    // Method to find a booking by its ID (if applicable)
    public BookingDetails findBookingById(Long id) {
        return bookingRepository.findById(id).orElse(null);
    }

    // Method to update booking details
    public BookingDetails updateBooking(BookingDetails bookingDetails) {
        if (bookingRepository.existsById(bookingDetails.getId())) {
            return bookingRepository.save(bookingDetails);
        } else {
            return null;
        }
    }

    // Method to delete a booking by its ID
    public void deleteBooking(Long id) {
        bookingRepository.deleteById(id);
    }

    // Additional methods related to booking logic can be added here
}
