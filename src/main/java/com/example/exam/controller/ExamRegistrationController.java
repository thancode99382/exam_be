package com.example.exam.controller;

import com.example.exam.common.ApiResponse;
import com.example.exam.dto.request.ExamRegistrationRequest;
import com.example.exam.dto.response.ExamRegistrationResponse;
import com.example.exam.service.interfaces.ExamRegistrationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/registrations")
@RequiredArgsConstructor
@Tag(name = "Exam Registrations", description = "Manage candidate exam registrations")
public class ExamRegistrationController {

    private final ExamRegistrationService service;

    @GetMapping
    @Operation(summary = "Get all registrations")
    public ResponseEntity<ApiResponse<List<ExamRegistrationResponse>>> getAll() {
        return ResponseEntity.ok(ApiResponse.success(service.getAll()));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get registration by ID")
    public ResponseEntity<ApiResponse<ExamRegistrationResponse>> getById(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.success(service.getById(id)));
    }

    @GetMapping("/by-exam/{examId}")
    @Operation(summary = "Get registrations by exam")
    public ResponseEntity<ApiResponse<List<ExamRegistrationResponse>>> getByExam(@PathVariable Long examId) {
        return ResponseEntity.ok(ApiResponse.success(service.getByExam(examId)));
    }

    @GetMapping("/by-room/{roomId}")
    @Operation(summary = "Get registrations by room")
    public ResponseEntity<ApiResponse<List<ExamRegistrationResponse>>> getByRoom(@PathVariable Long roomId) {
        return ResponseEntity.ok(ApiResponse.success(service.getByRoom(roomId)));
    }

    @GetMapping("/by-email")
    @Operation(summary = "Get registrations by candidate email")
    public ResponseEntity<ApiResponse<List<ExamRegistrationResponse>>> getByEmail(@RequestParam String email) {
        return ResponseEntity.ok(ApiResponse.success(service.getByEmail(email)));
    }

    @PostMapping
    @Operation(summary = "Create a new registration")
    public ResponseEntity<ApiResponse<ExamRegistrationResponse>> create(@Valid @RequestBody ExamRegistrationRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Registration created", service.create(request)));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update a registration")
    public ResponseEntity<ApiResponse<ExamRegistrationResponse>> update(@PathVariable Long id,
                                                                         @Valid @RequestBody ExamRegistrationRequest request) {
        return ResponseEntity.ok(ApiResponse.success("Registration updated", service.update(id, request)));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a registration")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.ok(ApiResponse.success("Registration deleted", null));
    }
}
