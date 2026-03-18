package org.example.labexamtrial.Controller;

import org.example.labexamtrial.model.booking;
import org.example.labexamtrial.service.bookingservice;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/bookings")
public class bookingController {

    private final bookingservice bookingService;

    public bookingController(bookingservice bookingService) {
        this.bookingService = bookingService;
    }

    @PostMapping
    public ResponseEntity<booking> createBooking(@Valid @RequestBody booking booking) {
        booking created = bookingService.createBooking(booking);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<booking>> getAllookings() {
        return ResponseEntity.ok(bookingService.getAllBookings());
    }

    @GetMapping("/{id}")
    public ResponseEntity<booking> getBookingById(@PathVariable Long id) {
        return ResponseEntity.ok(bookingService.getBookingById(id));
    }
}
