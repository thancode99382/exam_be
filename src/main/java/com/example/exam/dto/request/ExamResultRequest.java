package com.example.exam.dto.request;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class ExamResultRequest {

    @NotNull(message = "Registration ID is required")
    private Long registrationId;

    @DecimalMin(value = "0.0", message = "Score must be >= 0")
    @DecimalMax(value = "100.0", message = "Score must be <= 100")
    private BigDecimal score;

    @Size(max = 10)
    private String grade;

    private Boolean passed;

    @Size(max = 500)
    private String remarks;

    private LocalDateTime gradedAt;
}
