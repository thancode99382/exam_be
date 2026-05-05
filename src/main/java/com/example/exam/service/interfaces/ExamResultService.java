package com.example.exam.service.interfaces;

import com.example.exam.dto.request.ExamResultRequest;
import com.example.exam.dto.response.ExamResultResponse;
import java.util.List;

public interface ExamResultService {
    List<ExamResultResponse> getAll();
    ExamResultResponse getById(Long id);
    ExamResultResponse getByRegistration(Long registrationId);
    ExamResultResponse create(ExamResultRequest request);
    ExamResultResponse update(Long id, ExamResultRequest request);
    void delete(Long id);
}
