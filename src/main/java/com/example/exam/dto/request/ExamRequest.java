package com.example.exam.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;
import java.time.LocalDateTime;

@Data
public class ExamRequest {

    @NotNull(message = "Exam type ID is required")
    private Long examTypeId;

    @NotBlank(message = "Title is required")
    @Size(max = 255, message = "Title must be at most 255 characters")
    private String title;

    private LocalDateTime examDate;

    private Integer durationMin;

    @NotBlank(message = "Status is required")
    @Size(max = 50)
    private String status;
}
