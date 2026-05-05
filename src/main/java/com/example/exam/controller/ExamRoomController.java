package com.example.exam.controller;

import com.example.exam.common.ApiResponse;
import com.example.exam.dto.request.ExamRoomRequest;
import com.example.exam.dto.response.ExamRoomResponse;
import com.example.exam.service.interfaces.ExamRoomService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/exam-rooms")
@RequiredArgsConstructor
@Tag(name = "Exam Rooms", description = "Manage exam rooms")
public class ExamRoomController {

    private final ExamRoomService service;

    @GetMapping
    @Operation(summary = "Get all exam rooms")
    public ResponseEntity<ApiResponse<List<ExamRoomResponse>>> getAll() {
        return ResponseEntity.ok(ApiResponse.success(service.getAll()));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get exam room by ID")
    public ResponseEntity<ApiResponse<ExamRoomResponse>> getById(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.success(service.getById(id)));
    }

    @PostMapping
    @Operation(summary = "Create a new exam room")
    public ResponseEntity<ApiResponse<ExamRoomResponse>> create(@Valid @RequestBody ExamRoomRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Exam room created", service.create(request)));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update an exam room")
    public ResponseEntity<ApiResponse<ExamRoomResponse>> update(@PathVariable Long id,
                                                                 @Valid @RequestBody ExamRoomRequest request) {
        return ResponseEntity.ok(ApiResponse.success("Exam room updated", service.update(id, request)));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete an exam room")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.ok(ApiResponse.success("Exam room deleted", null));
    }
}
