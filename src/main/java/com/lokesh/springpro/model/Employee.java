package com.lokesh.springpro.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @NotBlank(message = "Name cannot be blank")
    @Size(min = 2, max = 50, message = "Name must be between 2 and 50 characters")
    private String name;

    @DecimalMin(value = "0.0", inclusive = false, message = "Salary must be greater than 0")
    private double salary;

    @NotBlank(message = "Department cannot be blank")
    private String dept;

    @NotNull(message = "Gender cannot be null")
    @Pattern(regexp = "Male|Female|M|F", message = "Gender must be Male/Female or M/F")
    private String gender;
}
