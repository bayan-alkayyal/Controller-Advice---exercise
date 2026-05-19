package com.example.Home.Service.System.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Provider {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotEmpty(message = "Name is required")
    @Column(nullable = false)
    private String name;

    @NotEmpty(message = "Phone number is required")
    @Pattern(regexp = "^05\\d{8}$", message = "Phone number must start with 05 and be 10 digits")
    @Column(nullable = false , unique = true)
    private String phoneNumber;

    @NotNull(message = "Category id is required")
    @Column(nullable = false)
    private Integer categoryId;

    @NotNull(message = "Price per hour is required")
    @Positive(message = "Price per hour must be positive number")
    @Column(nullable = false)
    private Double pricePerHour;

    @NotNull(message = "Availability is required")
    @Column(nullable = false)
    private Boolean isAvailable;
}
