package com.example.exam.service.interfaces;

import com.example.exam.dto.request.ExamTypeRequest;
import com.example.exam.dto.response.ExamTypeResponse;
import java.util.List;

public interface ExamTypeService {
    List<ExamTypeResponse> getAll();
    ExamTypeResponse getById(Long id);
    ExamTypeResponse create(ExamTypeRequest request);
    ExamTypeResponse update(Long id, ExamTypeRequest request);
    void delete(Long id);
}
