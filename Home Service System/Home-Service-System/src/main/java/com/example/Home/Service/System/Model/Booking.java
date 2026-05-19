package com.example.Home.Service.System.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotNull(message = "Customer id is required")
    @Column(nullable = false)
    private Integer customerId;

    @NotNull(message = "Category id is required")
    @Column(nullable = false)
    private Integer categoryId;

    @NotNull(message = "Provider id is required")
    @Column(nullable = false)
    private Integer providerId;

    @NotNull(message = "Booking date/time is required")
    @FutureOrPresent(message = "Booking date must be today or in the future")
    @Column(nullable = false)
    private LocalDateTime bookingDateTime;

    @NotNull(message = "Hours is required")
    @Positive(message = "Hours must be positive number")
    @Column(nullable = false)
    private Integer hours;


    @Pattern(regexp = "^(PENDING|CONFIRMED|IN_PROGRESS|COMPLETED|CANCELLED)$", message = "Invalid booking status")
    @Column(nullable = false)
    private String status;

}
