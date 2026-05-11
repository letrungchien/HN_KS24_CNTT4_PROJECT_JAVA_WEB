package org.example.project_java_web_n3.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.example.project_java_web_n3.model.*;
import org.example.project_java_web_n3.repository.*;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AcademicEvaluationService {

    private final MentoringSessionRepository mentoringSessionRepository;
    private final AcademicEvaluationRepository academicEvaluationRepository;
    private final BorrowingRecordRepository borrowingRecordRepository;
    private final BorrowingDetailRepository borrowingDetailRepository;
    private final EquipmentRepository equipmentRepository;

    @Transactional
    public void evaluate(
            Long sessionId,
            String comment,
            Integer score
    ){
        MentoringSession session =
                mentoringSessionRepository
                        .findById(sessionId)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Không tìm thấy session"
                                ));
        AcademicEvaluation evaluation =
                new AcademicEvaluation();
        evaluation.setSession(session);
        evaluation.setLecturer(session.getLecturer());
        evaluation.setStudent(session.getStudent());
        evaluation.setComment(comment);
        evaluation.setScore(score);
        academicEvaluationRepository.save(evaluation);
        session.setStatus("COMPLETED");
        mentoringSessionRepository.save(session);
    }

    @Transactional
    public void createBorrowingRecord(
            Long sessionId,
            Long equipmentId,
            Integer quantity
    ){
        MentoringSession session =
                mentoringSessionRepository
                        .findById(sessionId)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Không tìm thấy session"
                                ));

        Equipment equipment =
                equipmentRepository
                        .findById(equipmentId)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Không tìm thấy thiết bị"
                                ));

        BorrowingRecord record =
                new BorrowingRecord();
        record.setSession(session);
        record.setStatus("PENDING");
        borrowingRecordRepository.save(record);
        BorrowingDetail detail =
                new BorrowingDetail();
        detail.setRecord(record);
        detail.setEquipment(equipment);
        detail.setQuantity(quantity);
        borrowingDetailRepository.save(detail);
    }

}