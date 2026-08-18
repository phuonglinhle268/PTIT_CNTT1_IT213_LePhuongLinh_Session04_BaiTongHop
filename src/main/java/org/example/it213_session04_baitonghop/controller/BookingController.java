package org.example.it213_session04_baitonghop.controller;

import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.example.it213_session04_baitonghop.dto.ChatRequest;
import org.example.it213_session04_baitonghop.service.BookingService;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/api/v1/bookings")
public class BookingController {

    private final BookingService bookingService;

    public BookingController(BookingService bookingService){
        this.bookingService = bookingService;
    }

    @PostMapping("/extract")
    public String createBooking(@Valid @RequestBody ChatRequest chatRequest) {
        return bookingService.createBooking(chatRequest);

    }
}
