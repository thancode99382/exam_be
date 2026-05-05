package com.example.exam.service.impl;

import com.example.exam.dto.request.ExamTypeRequest;
import com.example.exam.dto.response.ExamTypeResponse;
import com.example.exam.entity.ExamType;
import com.example.exam.exception.ResourceNotFoundException;
import com.example.exam.repository.ExamTypeRepository;
import com.example.exam.service.interfaces.ExamTypeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ExamTypeServiceImpl implements ExamTypeService {

    private final ExamTypeRepository repository;

    @Override
    public List<ExamTypeResponse> getAll() {
        return repository.findAll().stream().map(this::toResponse).collect(Collectors.toList());
    }

    @Override
    public ExamTypeResponse getById(Long id) {
        return toResponse(findById(id));
    }

    @Override
    public ExamTypeResponse create(ExamTypeRequest request) {
        ExamType entity = ExamType.builder()
                .name(request.getName())
                .description(request.getDescription())
                .build();
        return toResponse(repository.save(entity));
    }

    @Override
    public ExamTypeResponse update(Long id, ExamTypeRequest request) {
        ExamType entity = findById(id);
        entity.setName(request.getName());
        entity.setDescription(request.getDescription());
        return toResponse(repository.save(entity));
    }

    @Override
    public void delete(Long id) {
        findById(id);
        repository.deleteById(id);
    }

    private ExamType findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("ExamType", id));
    }

    private ExamTypeResponse toResponse(ExamType e) {
        return ExamTypeResponse.builder()
                .id(e.getId())
                .name(e.getName())
                .description(e.getDescription())
                .createdAt(e.getCreatedAt())
                .build();
    }
}
