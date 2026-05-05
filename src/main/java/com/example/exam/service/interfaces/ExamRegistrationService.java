package com.example.exam.service.interfaces;

import com.example.exam.dto.request.ExamRegistrationRequest;
import com.example.exam.dto.response.ExamRegistrationResponse;
import java.util.List;

public interface ExamRegistrationService {
    List<ExamRegistrationResponse> getAll();
    ExamRegistrationResponse getById(Long id);
    ExamRegistrationResponse create(ExamRegistrationRequest request);
    ExamRegistrationResponse update(Long id, ExamRegistrationRequest request);
    void delete(Long id);
    List<ExamRegistrationResponse> getByExam(Long examId);
    List<ExamRegistrationResponse> getByRoom(Long roomId);
    List<ExamRegistrationResponse> getByEmail(String email);
}
