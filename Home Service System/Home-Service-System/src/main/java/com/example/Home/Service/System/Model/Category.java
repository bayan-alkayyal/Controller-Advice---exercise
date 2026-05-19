package com.example.Home.Service.System.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Category {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotEmpty(message = "Name is required")
    @Column(nullable = false , unique = true)
    private String name;

    @NotEmpty(message = "Description is required")
    @Size(min=10 , max = 150 , message = "Description must be between 10 and 150 characters")
    @Column(nullable = false)
    private String description;

}
