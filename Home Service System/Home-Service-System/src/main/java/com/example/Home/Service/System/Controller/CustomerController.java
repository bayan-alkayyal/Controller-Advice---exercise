package com.example.Home.Service.System.Controller;

import com.example.Home.Service.System.Api.ApiResponse;
import com.example.Home.Service.System.Model.Category;
import com.example.Home.Service.System.Model.Customer;
import com.example.Home.Service.System.Service.CustomerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.security.PublicKey;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/customer")
@RequiredArgsConstructor
public class CustomerController {

    private final CustomerService customerService ;

    @GetMapping("/get")
    public ResponseEntity<?> getCustomers(){
        return ResponseEntity.status(200).body(customerService.getCustomers());
    }


    @PostMapping("/add")
    public ResponseEntity<?> addCustomer(@RequestBody @Valid Customer customer){

        customerService.addCustomer(customer);
        return ResponseEntity.status(200).body(new ApiResponse("Customer added successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateCustomer(@PathVariable Integer id , @RequestBody @Valid Customer customer){

        customerService.updateCustomer(id, customer);
        return ResponseEntity.status(200).body(new ApiResponse("Customer updated successfully"));
    }


    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteCustomer(@PathVariable Integer id){

        customerService.deleteCustomer(id);
        return ResponseEntity.status(200).body(new ApiResponse("Customer deleted successfully"));
    }

    @GetMapping("/count/{customerId}")
    public ResponseEntity<?> countNumOfCompletedBooking(@PathVariable Integer customerId){

       Integer result= customerService.countNumOfCompletedBooking(customerId);
        return ResponseEntity.status(200).body(Map.of("completedBookings", result));
    }

    @PutMapping("/add-balance/{customerId}/{balance}")
    public ResponseEntity<?> addWalletBalance(@PathVariable Integer customerId , @PathVariable Double balance){

        customerService.addWalletBalance(customerId, balance);
        return ResponseEntity.status(200).body(new ApiResponse("Wallet balance added successfully"));
    }
}
