package com.example.exam.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class ExamRoomRequest {

    @NotBlank(message = "Room name is required")
    @Size(max = 100)
    private String roomName;

    @Size(max = 255)
    private String location;

    @Min(value = 1, message = "Capacity must be at least 1")
    private Integer capacity;
}
