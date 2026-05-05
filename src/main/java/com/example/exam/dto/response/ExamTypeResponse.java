package com.example.exam.dto.response;

import lombok.Builder;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@Builder
public class ExamTypeResponse {
    private Long id;
    private String name;
    private String description;
    private LocalDateTime createdAt;
}
