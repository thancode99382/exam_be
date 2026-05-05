package com.example.exam.controller;

import com.example.exam.common.ApiResponse;
import com.example.exam.dto.request.ExamResultRequest;
import com.example.exam.dto.response.ExamResultResponse;
import com.example.exam.service.interfaces.ExamResultService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/results")
@RequiredArgsConstructor
@Tag(name = "Exam Results", description = "Manage exam results and grades")
public class ExamResultController {

    private final ExamResultService service;

    @GetMapping
    @Operation(summary = "Get all results")
    public ResponseEntity<ApiResponse<List<ExamResultResponse>>> getAll() {
        return ResponseEntity.ok(ApiResponse.success(service.getAll()));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get result by ID")
    public ResponseEntity<ApiResponse<ExamResultResponse>> getById(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.success(service.getById(id)));
    }

    @GetMapping("/by-registration/{registrationId}")
    @Operation(summary = "Get result by registration ID")
    public ResponseEntity<ApiResponse<ExamResultResponse>> getByRegistration(@PathVariable Long registrationId) {
        return ResponseEntity.ok(ApiResponse.success(service.getByRegistration(registrationId)));
    }

    @PostMapping
    @Operation(summary = "Create a new result")
    public ResponseEntity<ApiResponse<ExamResultResponse>> create(@Valid @RequestBody ExamResultRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Result created", service.create(request)));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update a result")
    public ResponseEntity<ApiResponse<ExamResultResponse>> update(@PathVariable Long id,
                                                                   @Valid @RequestBody ExamResultRequest request) {
        return ResponseEntity.ok(ApiResponse.success("Result updated", service.update(id, request)));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a result")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.ok(ApiResponse.success("Result deleted", null));
    }
}
