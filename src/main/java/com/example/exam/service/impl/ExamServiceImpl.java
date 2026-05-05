package com.example.exam.service.impl;

import com.example.exam.dto.request.ExamRequest;
import com.example.exam.dto.response.ExamResponse;
import com.example.exam.entity.Exam;
import com.example.exam.entity.ExamType;
import com.example.exam.exception.ResourceNotFoundException;
import com.example.exam.repository.ExamRepository;
import com.example.exam.repository.ExamTypeRepository;
import com.example.exam.service.interfaces.ExamService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ExamServiceImpl implements ExamService {

    private final ExamRepository examRepository;
    private final ExamTypeRepository examTypeRepository;

    @Override
    public List<ExamResponse> getAll() {
        return examRepository.findAll().stream().map(this::toResponse).collect(Collectors.toList());
    }

    @Override
    public ExamResponse getById(Long id) {
        return toResponse(findById(id));
    }

    @Override
    public ExamResponse create(ExamRequest request) {
        ExamType examType = examTypeRepository.findById(request.getExamTypeId())
                .orElseThrow(() -> new ResourceNotFoundException("ExamType", request.getExamTypeId()));
        Exam entity = Exam.builder()
                .examType(examType)
                .title(request.getTitle())
                .examDate(request.getExamDate())
                .durationMin(request.getDurationMin())
                .status(request.getStatus())
                .build();
        return toResponse(examRepository.save(entity));
    }

    @Override
    public ExamResponse update(Long id, ExamRequest request) {
        Exam entity = findById(id);
        ExamType examType = examTypeRepository.findById(request.getExamTypeId())
                .orElseThrow(() -> new ResourceNotFoundException("ExamType", request.getExamTypeId()));
        entity.setExamType(examType);
        entity.setTitle(request.getTitle());
        entity.setExamDate(request.getExamDate());
        entity.setDurationMin(request.getDurationMin());
        entity.setStatus(request.getStatus());
        return toResponse(examRepository.save(entity));
    }

    @Override
    public void delete(Long id) {
        findById(id);
        examRepository.deleteById(id);
    }

    @Override
    public List<ExamResponse> getByExamType(Long examTypeId) {
        return examRepository.findByExamTypeId(examTypeId).stream().map(this::toResponse).collect(Collectors.toList());
    }

    @Override
    public List<ExamResponse> getByStatus(String status) {
        return examRepository.findByStatus(status).stream().map(this::toResponse).collect(Collectors.toList());
    }

    private Exam findById(Long id) {
        return examRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Exam", id));
    }

    private ExamResponse toResponse(Exam e) {
        return ExamResponse.builder()
                .id(e.getId())
                .examTypeId(e.getExamType().getId())
                .examTypeName(e.getExamType().getName())
                .title(e.getTitle())
                .examDate(e.getExamDate())
                .durationMin(e.getDurationMin())
                .status(e.getStatus())
                .createdAt(e.getCreatedAt())
                .build();
    }
}
