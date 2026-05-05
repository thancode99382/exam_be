package com.example.exam.dto.response;

import lombok.Builder;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
public class ExamResultResponse {
    private Long id;
    private Long registrationId;
    private String candidateName;
    private String candidateEmail;
    private BigDecimal score;
    private String grade;
    private Boolean passed;
    private String remarks;
    private LocalDateTime gradedAt;
}
