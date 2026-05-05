package com.example.exam.service.interfaces;

import com.example.exam.dto.request.ExamRequest;
import com.example.exam.dto.response.ExamResponse;
import java.util.List;

public interface ExamService {
    List<ExamResponse> getAll();
    ExamResponse getById(Long id);
    ExamResponse create(ExamRequest request);
    ExamResponse update(Long id, ExamRequest request);
    void delete(Long id);
    List<ExamResponse> getByExamType(Long examTypeId);
    List<ExamResponse> getByStatus(String status);
}
