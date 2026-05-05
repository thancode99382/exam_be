package com.example.exam.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "exam_registrations")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ExamRegistration {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "registration_id")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "exam_id", nullable = false)
    private Exam exam;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "room_id", nullable = false)
    private ExamRoom room;

    @Column(name = "candidate_name", length = 255)
    private String candidateName;

    @Column(name = "candidate_email", length = 255)
    private String candidateEmail;

    @Column(name = "registered_at")
    private LocalDateTime registeredAt;

    @Column(name = "status", length = 50)
    private String status; // REGISTERED | CANCELLED | ABSENT | PRESENT

    @PrePersist
    public void prePersist() {
        registeredAt = LocalDateTime.now();
    }
}
