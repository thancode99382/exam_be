package com.example.exam.dto.response;

import lombok.Builder;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@Builder
public class ExamRegistrationResponse {
    private Long id;
    private Long examId;
    private String examTitle;
    private Long roomId;
    private String roomName;
    private String candidateName;
    private String candidateEmail;
    private LocalDateTime registeredAt;
    private String status;
}
