package com.example.exam.dto.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ExamRoomResponse {
    private Long id;
    private String roomName;
    private String location;
    private Integer capacity;
}
