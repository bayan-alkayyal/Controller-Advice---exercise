package com.example.Home.Service.System.Controller;

import com.example.Home.Service.System.Api.ApiResponse;
import com.example.Home.Service.System.Model.Booking;
import com.example.Home.Service.System.Model.Payment;
import com.example.Home.Service.System.Service.PaymentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/payment")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService ;

    @GetMapping("/get")
    public ResponseEntity<?> getPayments(){
        return ResponseEntity.status(200).body(paymentService.getPayments());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addPayment(@RequestBody @Valid Payment payment){

        paymentService.addPayment(payment);
        return ResponseEntity.status(200).body(new ApiResponse("Payment added successfully"));
    }


    @PutMapping("/update/{id}")
    public ResponseEntity<?> updatePayment(@PathVariable Integer id , @RequestBody @Valid Payment payment){

        paymentService.updatePayment(id, payment);
        return ResponseEntity.status(200).body(new ApiResponse("Payment updated successfully"));
    }


    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deletePayment(@PathVariable Integer id) {

        paymentService.deletePayment(id);
        return ResponseEntity.status(200).body(new ApiResponse("Payment deleted successfully"));
    }


    @PutMapping("/pay/{bookingId}")
    public ResponseEntity<?> pay(@PathVariable Integer bookingId){

        paymentService.pay(bookingId);
        return  ResponseEntity.status(200).body(new ApiResponse("Payment completed successfully"));
    }

    @PutMapping("/cancel/{bookingId}")
    public ResponseEntity<?> paymentCancel(@PathVariable Integer bookingId){

        paymentService.paymentCancel(bookingId);
        return  ResponseEntity.status(200).body(new ApiResponse("Payment cancelled successfully"));
    }

    @GetMapping("/revenue/{providerId}")
    public ResponseEntity<?> getTotalRevenue(@PathVariable Integer providerId) {

        Double revenue = paymentService.totalRevenue(providerId);
        return ResponseEntity.status(200).body(Map.of("totalRevenue" , revenue));
    }







}
