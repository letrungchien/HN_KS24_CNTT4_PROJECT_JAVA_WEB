package org.example.project_java_web_n3.repository;

import org.example.project_java_web_n3.model.Lecturer;
import org.example.project_java_web_n3.model.MentoringSession;
import org.example.project_java_web_n3.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface LecturerRepository extends JpaRepository<Lecturer,Long> {
    Optional<Lecturer> findByUser(User user);
}
