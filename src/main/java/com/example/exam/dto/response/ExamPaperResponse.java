package com.example.exam.dto.response;

import lombok.Builder;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@Builder
public class ExamPaperResponse {
    private Long id;
    private Long examId;
    private String examTitle;
    private String title;
    private String filePath;
    private LocalDateTime uploadedAt;
}
