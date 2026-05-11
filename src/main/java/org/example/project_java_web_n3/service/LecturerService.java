package org.example.project_java_web_n3.service;

import lombok.RequiredArgsConstructor;
import org.example.project_java_web_n3.model.Lecturer;
import org.example.project_java_web_n3.model.MentoringSession;
import org.example.project_java_web_n3.model.User;
import org.example.project_java_web_n3.repository.LecturerRepository;
import org.example.project_java_web_n3.repository.MentoringSessionRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class LecturerService {

    private  final LecturerRepository lecturerRepository;
    private final MentoringSessionRepository mentoringSessionRepository;
    public List<Lecturer> getAllLecturer(){
        return lecturerRepository.findAll();
    }
    public Lecturer findById(Long id) {
        return lecturerRepository.findById(id).orElse(null);
    }
    public Lecturer getLecturerByUser(User user){

        return lecturerRepository
                .findByUser(user)
                .orElse(null);
    }
}
