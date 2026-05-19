package com.example.Home.Service.System.Controller;

import com.example.Home.Service.System.Api.ApiResponse;
import com.example.Home.Service.System.Model.Booking;
import com.example.Home.Service.System.Service.BookingService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/v1/booking")
@RequiredArgsConstructor
public class BookingController {

    private final BookingService bookingService ;

    @GetMapping("/get")
    public ResponseEntity<?> getBookings(){
        return ResponseEntity.status(200).body(bookingService.getBookings());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addBooking(@RequestBody @Valid Booking booking){

        bookingService.addBooking(booking);
        return ResponseEntity.status(200).body(new ApiResponse("Booking added successfully"));
    }


    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateBooking(@PathVariable Integer id , @RequestBody @Valid Booking booking){

        bookingService.updateBooking(id, booking);
        return ResponseEntity.status(200).body(new ApiResponse("Booking updated successfully"));
    }


    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteBooking(@PathVariable Integer id) {
        bookingService.deleteBooking(id);
        return ResponseEntity.status(200).body(new ApiResponse("Booking deleted successfully"));
    }


    @PutMapping("/start/{bookingId}")
    public ResponseEntity<?> startBooking(@PathVariable Integer bookingId){

        bookingService.startBooking(bookingId);
        return ResponseEntity.status(200).body(new ApiResponse("Booking started successfully"));
    }

    @PutMapping("complete/{bookingId}")
    public ResponseEntity<?> completeBooking(@PathVariable Integer bookingId){

        bookingService.completeBooking(bookingId);
        return ResponseEntity.status(200).body(new ApiResponse("Booking completed successfully"));
    }


    @PutMapping("cancel/{bookingId}")
    public ResponseEntity<?> cancelBooking(@PathVariable Integer bookingId){

        bookingService.cancelBooking(bookingId);
        return ResponseEntity.status(200).body(new ApiResponse("Booking cancelled successfully"));
    }

    @GetMapping("/get-booking/{customerId}")
    public ResponseEntity<?> getCustomerBookings(@PathVariable Integer customerId){

        List<Booking> customerBookings = bookingService.getCustomerBookings(customerId);
        return ResponseEntity.status(200).body(customerBookings);
    }

    @GetMapping("/get-provider-bookings/{providerId}/{status}")
    public ResponseEntity<?> getProviderBookings(@PathVariable Integer providerId , @PathVariable String status){

        List<Booking> providerBookings = bookingService.getProviderBookings(providerId, status);
        return ResponseEntity.status(200).body(providerBookings);
    }

    @GetMapping("/conflict/{customerId}/{hours}")
    public ResponseEntity<?> checkCustomerConflict(@PathVariable Integer customerId ,
                                                   @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
                                                   LocalDateTime newBookingStart ,
                                                   @PathVariable Integer hours){

        bookingService.checkCustomerConflict(customerId, newBookingStart, hours);
        return ResponseEntity.status(200).body(new ApiResponse("You can book in this time,No conflict"));
    }

    @GetMapping("/get-by-status/{status}")
    public ResponseEntity<?> getBookingByStatus(@PathVariable String status){
        return ResponseEntity.status(200).body(bookingService.getBookingByStatus(status));
    }


    @PostMapping("/book-by-wallet")
    public ResponseEntity<?> bookUsingWallet(@RequestBody @Valid Booking booking){

        bookingService.bookUsingWallet(booking);
        return ResponseEntity.status(200).body(new ApiResponse("Booking has been done successfully"));
    }





}
