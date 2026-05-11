package org.example.project_java_web_n3.repository;

import org.example.project_java_web_n3.model.Department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DeparmentRepository extends JpaRepository<Department,Long> {
}
