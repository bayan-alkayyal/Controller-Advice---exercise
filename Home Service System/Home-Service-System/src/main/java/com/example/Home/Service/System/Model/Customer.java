package com.example.Home.Service.System.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotEmpty(message = "Name is required")
    @Size(min=3 , message = "Name must contain at least 3 characters")
    @Column(nullable = false)
    private String name;

    @NotEmpty(message = "Phone number is required")
    @Pattern(regexp = "^05\\d{8}$", message = "Phone number must be exactly 10 digits and start with 05")
    @Column(nullable = false , unique = true)
    private String phoneNumber;

    @NotEmpty(message = "Email is required")
    @Column(nullable = false , unique = true)
    private String email ;

    @NotEmpty(message = "Address is required")
    @Column(nullable = false)
    private String address;


    @PositiveOrZero
    @Column(nullable = false)
    private Double walletBalance = 0.0 ;

}
