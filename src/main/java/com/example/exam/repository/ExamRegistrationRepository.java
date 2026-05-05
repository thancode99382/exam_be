package com.example.exam.repository;

import com.example.exam.entity.ExamRegistration;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ExamRegistrationRepository extends JpaRepository<ExamRegistration, Long> {
    List<ExamRegistration> findByExamId(Long examId);
    List<ExamRegistration> findByRoomId(Long roomId);
    List<ExamRegistration> findByCandidateEmail(String candidateEmail);
}
