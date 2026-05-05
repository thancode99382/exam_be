package com.example.exam.controller;

import com.example.exam.common.ApiResponse;
import com.example.exam.dto.request.ExamRequest;
import com.example.exam.dto.response.ExamResponse;
import com.example.exam.service.interfaces.ExamService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/exams")
@RequiredArgsConstructor
@Tag(name = "Exams", description = "Manage exam events")
public class ExamController {

    private final ExamService service;

    @GetMapping
    @Operation(summary = "Get all exams")
    public ResponseEntity<ApiResponse<List<ExamResponse>>> getAll() {
        return ResponseEntity.ok(ApiResponse.success(service.getAll()));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get exam by ID")
    public ResponseEntity<ApiResponse<ExamResponse>> getById(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.success(service.getById(id)));
    }

    @GetMapping("/by-type/{examTypeId}")
    @Operation(summary = "Get exams by exam type")
    public ResponseEntity<ApiResponse<List<ExamResponse>>> getByType(@PathVariable Long examTypeId) {
        return ResponseEntity.ok(ApiResponse.success(service.getByExamType(examTypeId)));
    }

    @GetMapping("/by-status")
    @Operation(summary = "Get exams by status")
    public ResponseEntity<ApiResponse<List<ExamResponse>>> getByStatus(@RequestParam String status) {
        return ResponseEntity.ok(ApiResponse.success(service.getByStatus(status)));
    }

    @PostMapping
    @Operation(summary = "Create a new exam")
    public ResponseEntity<ApiResponse<ExamResponse>> create(@Valid @RequestBody ExamRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Exam created", service.create(request)));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update an exam")
    public ResponseEntity<ApiResponse<ExamResponse>> update(@PathVariable Long id,
                                                             @Valid @RequestBody ExamRequest request) {
        return ResponseEntity.ok(ApiResponse.success("Exam updated", service.update(id, request)));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete an exam")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.ok(ApiResponse.success("Exam deleted", null));
    }
}
