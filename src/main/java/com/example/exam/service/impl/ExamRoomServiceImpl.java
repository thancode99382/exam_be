package com.example.exam.service.impl;

import com.example.exam.dto.request.ExamRoomRequest;
import com.example.exam.dto.response.ExamRoomResponse;
import com.example.exam.entity.ExamRoom;
import com.example.exam.exception.ResourceNotFoundException;
import com.example.exam.repository.ExamRoomRepository;
import com.example.exam.service.interfaces.ExamRoomService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ExamRoomServiceImpl implements ExamRoomService {

    private final ExamRoomRepository repository;

    @Override
    public List<ExamRoomResponse> getAll() {
        return repository.findAll().stream().map(this::toResponse).collect(Collectors.toList());
    }

    @Override
    public ExamRoomResponse getById(Long id) {
        return toResponse(findById(id));
    }

    @Override
    public ExamRoomResponse create(ExamRoomRequest request) {
        ExamRoom entity = ExamRoom.builder()
                .roomName(request.getRoomName())
                .location(request.getLocation())
                .capacity(request.getCapacity())
                .build();
        return toResponse(repository.save(entity));
    }

    @Override
    public ExamRoomResponse update(Long id, ExamRoomRequest request) {
        ExamRoom entity = findById(id);
        entity.setRoomName(request.getRoomName());
        entity.setLocation(request.getLocation());
        entity.setCapacity(request.getCapacity());
        return toResponse(repository.save(entity));
    }

    @Override
    public void delete(Long id) {
        findById(id);
        repository.deleteById(id);
    }

    private ExamRoom findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("ExamRoom", id));
    }

    private ExamRoomResponse toResponse(ExamRoom e) {
        return ExamRoomResponse.builder()
                .id(e.getId())
                .roomName(e.getRoomName())
                .location(e.getLocation())
                .capacity(e.getCapacity())
                .build();
    }
}
