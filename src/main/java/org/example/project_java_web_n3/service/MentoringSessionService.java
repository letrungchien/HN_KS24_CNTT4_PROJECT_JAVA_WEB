package org.example.project_java_web_n3.service;

import lombok.RequiredArgsConstructor;
import org.example.project_java_web_n3.dto.MentoringSessionDTO;
import org.example.project_java_web_n3.model.Lecturer;
import org.example.project_java_web_n3.model.MentoringSession;
import org.example.project_java_web_n3.model.User;
import org.example.project_java_web_n3.repository.LecturerRepository;
import org.example.project_java_web_n3.repository.MentoringSessionRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MentoringSessionService {

    private final MentoringSessionRepository mentoringSessionRepository;

    private final LecturerRepository lecturerRepository;

    public void createBooking(
            MentoringSessionDTO dto,
            User student
    ) {

        Lecturer lecturer = lecturerRepository
                .findById(dto.getLecturerId())
                .orElseThrow(() ->
                        new RuntimeException(
                                "Không tìm thấy giảng viên"
                        ));

        boolean exists =
                mentoringSessionRepository
                        .existsByLecturerAndSessionDateAndStartTime(
                                lecturer,
                                dto.getSessionDate(),
                                dto.getStartTime()
                        );

        if (exists) {

            throw new RuntimeException(
                    "Khung giờ này đã được đặt"
            );
        }

        MentoringSession mentoringSession =
                new MentoringSession();

        mentoringSession.setStudent(student);

        mentoringSession.setLecturer(lecturer);

        mentoringSession.setSessionDate(
                dto.getSessionDate()
        );

        mentoringSession.setStartTime(
                dto.getStartTime()
        );

        mentoringSession.setStatus("PENDING");

        mentoringSessionRepository.save(
                mentoringSession
        );
    }


    public List<MentoringSession>
    getStatus(String status) {

        return mentoringSessionRepository
                .findByStatus(status);
    }

    public MentoringSession findById(Long id){

        return mentoringSessionRepository
                .findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Không tìm thấy lịch"
                        ));
    }


    public void save(MentoringSession session){

        mentoringSessionRepository.save(session);
    }

    public List<MentoringSession> findByStudent(User student){
        return mentoringSessionRepository.findByStudent(student);
    }
    public List<MentoringSession> findByLecturer(Lecturer lecturer){
        return mentoringSessionRepository.findByLecturer(lecturer);
    }

}