package com.example.exam.service.interfaces;

import com.example.exam.dto.request.ExamRoomRequest;
import com.example.exam.dto.response.ExamRoomResponse;
import java.util.List;

public interface ExamRoomService {
    List<ExamRoomResponse> getAll();
    ExamRoomResponse getById(Long id);
    ExamRoomResponse create(ExamRoomRequest request);
    ExamRoomResponse update(Long id, ExamRoomRequest request);
    void delete(Long id);
}
