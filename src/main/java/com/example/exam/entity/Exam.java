package com.example.exam.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "exams")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Exam {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "exam_id")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "exam_type_id", nullable = false)
    private ExamType examType;

    @Column(name = "title", nullable = false, length = 255)
    private String title;

    @Column(name = "exam_date")
    private LocalDateTime examDate;

    @Column(name = "duration_min")
    private Integer durationMin;

    @Column(name = "status", length = 50)
    private String status; // SCHEDULED | ONGOING | COMPLETED | CANCELLED

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @PrePersist
    public void prePersist() {
        createdAt = LocalDateTime.now();
    }
}
