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
public class Review {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotNull(message = "Booking id is required")
    @Column(nullable = false , unique = true)
    private Integer bookingId;


    @Column(nullable = false)
    private Integer customerId ;


    @Column(nullable = false)
    private Integer providerId;

    @NotNull(message = "Rating is required")
    @Min(1)
    @Max(5)
    @Column(nullable = false)
    private Integer rating;//يكون التقييم من 5

    @NotEmpty(message = "Comment is required")
    @Size(min = 5 , max = 150 , message = "Comment must be between 5 and 150 characters")
    @Column(nullable = false)
    private String comment;

    @Column(nullable = false)
    private Integer likes = 0;

}
