package com.example.exam.service.impl;

import com.example.exam.dto.request.ExamResultRequest;
import com.example.exam.dto.response.ExamResultResponse;
import com.example.exam.entity.ExamRegistration;
import com.example.exam.entity.ExamResult;
import com.example.exam.exception.ResourceNotFoundException;
import com.example.exam.repository.ExamRegistrationRepository;
import com.example.exam.repository.ExamResultRepository;
import com.example.exam.service.interfaces.ExamResultService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ExamResultServiceImpl implements ExamResultService {

    private final ExamResultRepository repository;
    private final ExamRegistrationRepository registrationRepository;

    @Override
    public List<ExamResultResponse> getAll() {
        return repository.findAll().stream().map(this::toResponse).collect(Collectors.toList());
    }

    @Override
    public ExamResultResponse getById(Long id) {
        return toResponse(findById(id));
    }

    @Override
    public ExamResultResponse getByRegistration(Long registrationId) {
        return repository.findByRegistrationId(registrationId)
                .map(this::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException("ExamResult for registration", registrationId));
    }

    @Override
    public ExamResultResponse create(ExamResultRequest request) {
        ExamRegistration registration = registrationRepository.findById(request.getRegistrationId())
                .orElseThrow(() -> new ResourceNotFoundException("ExamRegistration", request.getRegistrationId()));
        ExamResult entity = ExamResult.builder()
                .registration(registration)
                .score(request.getScore())
                .grade(request.getGrade())
                .passed(request.getPassed())
                .remarks(request.getRemarks())
                .gradedAt(request.getGradedAt())
                .build();
        return toResponse(repository.save(entity));
    }

    @Override
    public ExamResultResponse update(Long id, ExamResultRequest request) {
        ExamResult entity = findById(id);
        ExamRegistration registration = registrationRepository.findById(request.getRegistrationId())
                .orElseThrow(() -> new ResourceNotFoundException("ExamRegistration", request.getRegistrationId()));
        entity.setRegistration(registration);
        entity.setScore(request.getScore());
        entity.setGrade(request.getGrade());
        entity.setPassed(request.getPassed());
        entity.setRemarks(request.getRemarks());
        entity.setGradedAt(request.getGradedAt());
        return toResponse(repository.save(entity));
    }

    @Override
    public void delete(Long id) {
        findById(id);
        repository.deleteById(id);
    }

    private ExamResult findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("ExamResult", id));
    }

    private ExamResultResponse toResponse(ExamResult e) {
        return ExamResultResponse.builder()
                .id(e.getId())
                .registrationId(e.getRegistration().getId())
                .candidateName(e.getRegistration().getCandidateName())
                .candidateEmail(e.getRegistration().getCandidateEmail())
                .score(e.getScore())
                .grade(e.getGrade())
                .passed(e.getPassed())
                .remarks(e.getRemarks())
                .gradedAt(e.getGradedAt())
                .build();
    }
}
