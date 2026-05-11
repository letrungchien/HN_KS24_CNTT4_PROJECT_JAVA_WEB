package org.example.project_java_web_n3.service;

import lombok.RequiredArgsConstructor;
import org.example.project_java_web_n3.model.Department;
import org.example.project_java_web_n3.repository.DeparmentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DeparmentService {
    private final DeparmentRepository deparmentRepository;

  public   List<Department> getAll(){
        return deparmentRepository.findAll();
    }
}
