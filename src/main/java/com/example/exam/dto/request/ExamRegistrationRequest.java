package com.example.exam.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class ExamRegistrationRequest {

    @NotNull(message = "Exam ID is required")
    private Long examId;

    @NotNull(message = "Room ID is required")
    private Long roomId;

    @NotBlank(message = "Candidate name is required")
    @Size(max = 255)
    private String candidateName;

    @NotBlank(message = "Candidate email is required")
    @Email(message = "Invalid email format")
    @Size(max = 255)
    private String candidateEmail;

    @NotBlank(message = "Status is required")
    @Size(max = 50)
    private String status;
}
