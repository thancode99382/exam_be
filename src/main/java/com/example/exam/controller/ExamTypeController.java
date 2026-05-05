package com.example.exam.controller;

import com.example.exam.common.ApiResponse;
import com.example.exam.dto.request.ExamTypeRequest;
import com.example.exam.dto.response.ExamTypeResponse;
import com.example.exam.service.interfaces.ExamTypeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/exam-types")
@RequiredArgsConstructor
@Tag(name = "Exam Types", description = "Manage exam type categories")
public class ExamTypeController {

    private final ExamTypeService service;

    @GetMapping
    @Operation(summary = "Get all exam types")
    public ResponseEntity<ApiResponse<List<ExamTypeResponse>>> getAll() {
        return ResponseEntity.ok(ApiResponse.success(service.getAll()));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get exam type by ID")
    public ResponseEntity<ApiResponse<ExamTypeResponse>> getById(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.success(service.getById(id)));
    }

    @PostMapping
    @Operation(summary = "Create a new exam type")
    public ResponseEntity<ApiResponse<ExamTypeResponse>> create(@Valid @RequestBody ExamTypeRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Exam type created", service.create(request)));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update an exam type")
    public ResponseEntity<ApiResponse<ExamTypeResponse>> update(@PathVariable Long id,
                                                                 @Valid @RequestBody ExamTypeRequest request) {
        return ResponseEntity.ok(ApiResponse.success("Exam type updated", service.update(id, request)));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete an exam type")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.ok(ApiResponse.success("Exam type deleted", null));
    }
}
