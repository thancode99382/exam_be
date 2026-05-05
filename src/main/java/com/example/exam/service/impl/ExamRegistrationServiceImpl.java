package com.example.exam.service.impl;

import com.example.exam.dto.request.ExamRegistrationRequest;
import com.example.exam.dto.response.ExamRegistrationResponse;
import com.example.exam.entity.Exam;
import com.example.exam.entity.ExamRegistration;
import com.example.exam.entity.ExamRoom;
import com.example.exam.exception.ResourceNotFoundException;
import com.example.exam.repository.ExamRegistrationRepository;
import com.example.exam.repository.ExamRepository;
import com.example.exam.repository.ExamRoomRepository;
import com.example.exam.service.interfaces.ExamRegistrationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ExamRegistrationServiceImpl implements ExamRegistrationService {

    private final ExamRegistrationRepository repository;
    private final ExamRepository examRepository;
    private final ExamRoomRepository roomRepository;

    @Override
    public List<ExamRegistrationResponse> getAll() {
        return repository.findAll().stream().map(this::toResponse).collect(Collectors.toList());
    }

    @Override
    public ExamRegistrationResponse getById(Long id) {
        return toResponse(findById(id));
    }

    @Override
    public ExamRegistrationResponse create(ExamRegistrationRequest request) {
        Exam exam = examRepository.findById(request.getExamId())
                .orElseThrow(() -> new ResourceNotFoundException("Exam", request.getExamId()));
        ExamRoom room = roomRepository.findById(request.getRoomId())
                .orElseThrow(() -> new ResourceNotFoundException("ExamRoom", request.getRoomId()));
        ExamRegistration entity = ExamRegistration.builder()
                .exam(exam)
                .room(room)
                .candidateName(request.getCandidateName())
                .candidateEmail(request.getCandidateEmail())
                .status(request.getStatus())
                .build();
        return toResponse(repository.save(entity));
    }

    @Override
    public ExamRegistrationResponse update(Long id, ExamRegistrationRequest request) {
        ExamRegistration entity = findById(id);
        Exam exam = examRepository.findById(request.getExamId())
                .orElseThrow(() -> new ResourceNotFoundException("Exam", request.getExamId()));
        ExamRoom room = roomRepository.findById(request.getRoomId())
                .orElseThrow(() -> new ResourceNotFoundException("ExamRoom", request.getRoomId()));
        entity.setExam(exam);
        entity.setRoom(room);
        entity.setCandidateName(request.getCandidateName());
        entity.setCandidateEmail(request.getCandidateEmail());
        entity.setStatus(request.getStatus());
        return toResponse(repository.save(entity));
    }

    @Override
    public void delete(Long id) {
        findById(id);
        repository.deleteById(id);
    }

    @Override
    public List<ExamRegistrationResponse> getByExam(Long examId) {
        return repository.findByExamId(examId).stream().map(this::toResponse).collect(Collectors.toList());
    }

    @Override
    public List<ExamRegistrationResponse> getByRoom(Long roomId) {
        return repository.findByRoomId(roomId).stream().map(this::toResponse).collect(Collectors.toList());
    }

    @Override
    public List<ExamRegistrationResponse> getByEmail(String email) {
        return repository.findByCandidateEmail(email).stream().map(this::toResponse).collect(Collectors.toList());
    }

    private ExamRegistration findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("ExamRegistration", id));
    }

    private ExamRegistrationResponse toResponse(ExamRegistration e) {
        return ExamRegistrationResponse.builder()
                .id(e.getId())
                .examId(e.getExam().getId())
                .examTitle(e.getExam().getTitle())
                .roomId(e.getRoom().getId())
                .roomName(e.getRoom().getRoomName())
                .candidateName(e.getCandidateName())
                .candidateEmail(e.getCandidateEmail())
                .registeredAt(e.getRegisteredAt())
                .status(e.getStatus())
                .build();
    }
}
