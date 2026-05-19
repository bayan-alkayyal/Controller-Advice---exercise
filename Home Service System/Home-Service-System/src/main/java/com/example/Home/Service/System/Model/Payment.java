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
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotNull(message = "Booking id is required")
    @Column(nullable = false , unique = true)
    private Integer bookingId;

    @NotNull(message = "Total price is required")
    @Positive(message = "Total price must be positive number")
    @Column(nullable = false)
    private Double totalPrice;

    @NotEmpty(message = "Payment status is required")
    @Pattern(regexp = "^(PENDING|PAID|CANCELLED|REFUNDED)$" , message = "Status must be PENDING or PAID or CANCELLED")
    @Column(nullable = false)
    private String status;

    @PositiveOrZero(message = "Refund amount cannot be negative")
    @Column(nullable = false)
    private Double refundAmount = 0.0 ;

}
