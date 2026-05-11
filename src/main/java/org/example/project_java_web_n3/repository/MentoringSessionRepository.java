package org.example.project_java_web_n3.repository;

import org.example.project_java_web_n3.model.Lecturer;
import org.example.project_java_web_n3.model.MentoringSession;
import org.example.project_java_web_n3.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public interface MentoringSessionRepository extends JpaRepository<MentoringSession,Long> {
    boolean existsByLecturerAndSessionDateAndStartTime(
            Lecturer lecturer,
            LocalDate sessionDate,
            LocalTime startTime
    );
    List<MentoringSession> findByStatus(String status);
    List<MentoringSession> findByStudent(User student);
    List<MentoringSession> findByLecturer(Lecturer lecturer);

}
