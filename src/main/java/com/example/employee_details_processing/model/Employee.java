package com.example.employee_details_processing.model;



import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import java.time.LocalDate;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.math.BigDecimal;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Name cannot be empty")
    private String name;

    @NotBlank(message = "Department cannot be empty")
    private String department;

    @NotBlank(message = "Phone number is required")
    @Pattern(
            regexp = "^\\+[1-9]\\d{1,14}$",
            message = "Phone number must be in international format (e.g. +919876543210)"
    ) @Column(unique = true, nullable = false)
    private String phoneNumber;

    @NotBlank(message = "Address cannot be empty")
    private String address;

    @NotNull(message = "Salary is required")
    @DecimalMin(value = "1000.00", message = "Salary must be at least 1000")
    private BigDecimal salary;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd/MM/yyyy")
    @Column(nullable = false, updatable = false)
    @Setter(AccessLevel.NONE)
    private LocalDate joinDate;

    @PrePersist
    protected void onCreate() {
        this.joinDate = LocalDate.now();
    }

    public void setJoinDateInternal(LocalDate joinDate) {
        this.joinDate = joinDate;
    }
}

