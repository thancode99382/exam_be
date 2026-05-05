package com.example.exam.service.interfaces;

import com.example.exam.dto.request.ExamPaperRequest;
import com.example.exam.dto.response.ExamPaperResponse;
import java.util.List;

public interface ExamPaperService {
    List<ExamPaperResponse> getAll();
    ExamPaperResponse getById(Long id);
    ExamPaperResponse create(ExamPaperRequest request);
    ExamPaperResponse update(Long id, ExamPaperRequest request);
    void delete(Long id);
    List<ExamPaperResponse> getByExam(Long examId);
}
