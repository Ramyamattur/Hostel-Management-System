package com.hostel.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;

public record HostelStudentDTO(
        Integer id,
        @NotBlank(message = "Student name is required")
        @Size(max = 100, message = "Student name must be at most 100 characters")
        String studentName,
        @NotBlank(message = "Room number is required")
        @Pattern(regexp = "^[A-Za-z]{0,2}-?\\d{1,4}$", message = "Room number format is invalid (examples: 101, A101, A-101)")
        String roomNumber,
        @NotNull(message = "Admission date is required")
        @PastOrPresent(message = "Admission date cannot be in the future")
        LocalDate admissionDate,
        @NotNull(message = "Fees paid is required")
        @DecimalMin(value = "0.0", message = "Fees paid cannot be negative")
        BigDecimal feesPaid,
        BigDecimal pendingFees   // calculated by the service layer, ignored on input
) {}
