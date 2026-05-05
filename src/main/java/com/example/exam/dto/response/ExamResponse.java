package com.example.exam.dto.response;

import lombok.Builder;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@Builder
public class ExamResponse {
    private Long id;
    private Long examTypeId;
    private String examTypeName;
    private String title;
    private LocalDateTime examDate;
    private Integer durationMin;
    private String status;
    private LocalDateTime createdAt;
}
