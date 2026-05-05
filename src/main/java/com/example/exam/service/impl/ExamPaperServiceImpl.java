package com.example.exam.service.impl;

import com.example.exam.dto.request.ExamPaperRequest;
import com.example.exam.dto.response.ExamPaperResponse;
import com.example.exam.entity.Exam;
import com.example.exam.entity.ExamPaper;
import com.example.exam.exception.ResourceNotFoundException;
import com.example.exam.repository.ExamPaperRepository;
import com.example.exam.repository.ExamRepository;
import com.example.exam.service.interfaces.ExamPaperService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ExamPaperServiceImpl implements ExamPaperService {

    private final ExamPaperRepository repository;
    private final ExamRepository examRepository;

    @Override
    public List<ExamPaperResponse> getAll() {
        return repository.findAll().stream().map(this::toResponse).collect(Collectors.toList());
    }

    @Override
    public ExamPaperResponse getById(Long id) {
        return toResponse(findById(id));
    }

    @Override
    public ExamPaperResponse create(ExamPaperRequest request) {
        Exam exam = examRepository.findById(request.getExamId())
                .orElseThrow(() -> new ResourceNotFoundException("Exam", request.getExamId()));
        ExamPaper entity = ExamPaper.builder()
                .exam(exam)
                .title(request.getTitle())
                .filePath(request.getFilePath())
                .build();
        return toResponse(repository.save(entity));
    }

    @Override
    public ExamPaperResponse update(Long id, ExamPaperRequest request) {
        ExamPaper entity = findById(id);
        Exam exam = examRepository.findById(request.getExamId())
                .orElseThrow(() -> new ResourceNotFoundException("Exam", request.getExamId()));
        entity.setExam(exam);
        entity.setTitle(request.getTitle());
        entity.setFilePath(request.getFilePath());
        return toResponse(repository.save(entity));
    }

    @Override
    public void delete(Long id) {
        findById(id);
        repository.deleteById(id);
    }

    @Override
    public List<ExamPaperResponse> getByExam(Long examId) {
        return repository.findByExamId(examId).stream().map(this::toResponse).collect(Collectors.toList());
    }

    private ExamPaper findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("ExamPaper", id));
    }

    private ExamPaperResponse toResponse(ExamPaper e) {
        return ExamPaperResponse.builder()
                .id(e.getId())
                .examId(e.getExam().getId())
                .examTitle(e.getExam().getTitle())
                .title(e.getTitle())
                .filePath(e.getFilePath())
                .uploadedAt(e.getUploadedAt())
                .build();
    }
}
