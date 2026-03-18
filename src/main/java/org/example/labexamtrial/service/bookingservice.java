package org.example.labexamtrial.service;


import org.example.labexamtrial.model.booking;
import org.example.labexamtrial.exception.BookingConflict;
import org.example.labexamtrial.exception.bookingNOTFound;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class bookingservice {

    private final List<booking> bookings = new ArrayList<>();

    public booking createBooking(booking booking) {

        // 1️⃣ Check duplicate booking ID
        boolean idExists = bookings.stream()
                .anyMatch(b -> b.getBookingId().equals(booking.getBookingId()));

        if (idExists) {
            throw new BookingConflict("Booking ID already exists.");
        }

        // 2️⃣ Check for time conflicts
        for (booking existing : bookings) {

            if (existing.getRoomNumber().equals(booking.getRoomNumber())
                    && existing.getBookingDate().equals(booking.getBookingDate())) {

                int newStart = booking.getStartHour();
                int newEnd = booking.getEndHour();

                int existingStart = existing.getStartHour();
                int existingEnd = existing.getEndHour();

                boolean overlap = newStart < existingEnd && newEnd > existingStart;

                if (overlap) {
                    throw new BookingConflict("Booking time conflicts with an existing booking.");
                }
            }
        }

        bookings.add(booking);
        return booking;
    }

    public List<booking> getAllBookings() {
        return bookings;
    }

    public booking getBookingById(Long id) {
        return bookings.stream()
                .filter(b -> b.getBookingId().equals(id))
                .findFirst()
                .orElseThrow(() -> new bookingNOTFound("Booking not found with id: " + id));
    }
}