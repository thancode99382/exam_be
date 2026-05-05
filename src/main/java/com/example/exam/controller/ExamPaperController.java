package com.example.exam.controller;

import com.example.exam.common.ApiResponse;
import com.example.exam.dto.request.ExamPaperRequest;
import com.example.exam.dto.response.ExamPaperResponse;
import com.example.exam.service.interfaces.ExamPaperService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/exam-papers")
@RequiredArgsConstructor
@Tag(name = "Exam Papers", description = "Manage exam question papers")
public class ExamPaperController {

    private final ExamPaperService service;

    @GetMapping
    @Operation(summary = "Get all exam papers")
    public ResponseEntity<ApiResponse<List<ExamPaperResponse>>> getAll() {
        return ResponseEntity.ok(ApiResponse.success(service.getAll()));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get exam paper by ID")
    public ResponseEntity<ApiResponse<ExamPaperResponse>> getById(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.success(service.getById(id)));
    }

    @GetMapping("/by-exam/{examId}")
    @Operation(summary = "Get papers by exam")
    public ResponseEntity<ApiResponse<List<ExamPaperResponse>>> getByExam(@PathVariable Long examId) {
        return ResponseEntity.ok(ApiResponse.success(service.getByExam(examId)));
    }

    @PostMapping
    @Operation(summary = "Create a new exam paper")
    public ResponseEntity<ApiResponse<ExamPaperResponse>> create(@Valid @RequestBody ExamPaperRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Exam paper created", service.create(request)));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update an exam paper")
    public ResponseEntity<ApiResponse<ExamPaperResponse>> update(@PathVariable Long id,
                                                                  @Valid @RequestBody ExamPaperRequest request) {
        return ResponseEntity.ok(ApiResponse.success("Exam paper updated", service.update(id, request)));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete an exam paper")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.ok(ApiResponse.success("Exam paper deleted", null));
    }
}
