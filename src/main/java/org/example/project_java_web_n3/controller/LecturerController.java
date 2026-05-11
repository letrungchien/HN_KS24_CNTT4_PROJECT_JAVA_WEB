package org.example.project_java_web_n3.controller;

import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;;
import org.example.project_java_web_n3.model.Lecturer;
import org.example.project_java_web_n3.model.MentoringSession;
import org.example.project_java_web_n3.model.User;
import org.example.project_java_web_n3.repository.EquipmentRepository;
import org.example.project_java_web_n3.service.AcademicEvaluationService;
import org.example.project_java_web_n3.service.BorrowingRecordService;
import org.example.project_java_web_n3.service.LecturerService;
import org.example.project_java_web_n3.service.MentoringSessionService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.support.SessionStatus;

import java.util.List;

@Controller
@RequestMapping("/lecturer")
@RequiredArgsConstructor
public class LecturerController {

private final MentoringSessionService mentoringSessionService;
    private final AcademicEvaluationService evaluationService;
   private final LecturerService lecturerService;
    private final EquipmentRepository equipmentRepository;

    @GetMapping("/home")
    public String lecturerHome() {
        return "lecturer_home";
    }

    @GetMapping("/sessions")
    public String pendingSessions(Model model, HttpSession session){
        User user = (User) session.getAttribute("user");

        Lecturer lecturer = lecturerService.getLecturerByUser(user);

        List<MentoringSession> sessions = mentoringSessionService.findByLecturer(lecturer);

        sessions = sessions.stream()
                .filter(s -> "PENDING".equals(s.getStatus()))
                .toList();
        model.addAttribute("sessions", sessions);

        return "lecturer_sessions";
    }
    @GetMapping("/confirm/{id}")
    public String confirmSession(@PathVariable Long id){
        MentoringSession session = mentoringSessionService.findById(id);
        session.setStatus("CONFIRMED");
        mentoringSessionService.save(session);
        return "redirect:/lecturer/sessions";
    }


    @GetMapping("/sessions/confirmed")
    public String confirmedSessions(Model model, HttpSession session){
        User user = (User) session.getAttribute("user");

        Lecturer lecturer = lecturerService.getLecturerByUser(user);

        List<MentoringSession> sessions = mentoringSessionService.findByLecturer(lecturer);

        sessions = sessions.stream()
                .filter(s -> "CONFIRMED"
                        .equals(s.getStatus()))
                .toList();

        model.addAttribute("sessions", sessions);
        return "lecturer_sessions_confirmed";
    }

    @GetMapping("/evaluate/{id}")
    public String evaluateForm(@PathVariable Long id, Model model){
        MentoringSession session = mentoringSessionService.findById(id);
        model.addAttribute("sessio", session);
        model.addAttribute("equipments", equipmentRepository.findAll());
        return "lecturer_evaluate_form";
    }
    @PostMapping("/evaluate")
    public String evaluate(
            @RequestParam Long sessionId,
            @RequestParam String comment,
            @RequestParam Integer score
    ){
        evaluationService.evaluate(sessionId, comment, score);
        return "redirect:/lecturer/sessions/confirmed";
    }

    @GetMapping("/borrowing/add/{sessionId}")
    public String borrowingForm(@PathVariable Long sessionId, Model model){
        model.addAttribute("mentoringSession", mentoringSessionService.findById(sessionId));
        model.addAttribute("equipments", equipmentRepository.findAll());
        return "borrowing";
    }
    @PostMapping("/borrowing/create")
    public String createBorrowing(
            @RequestParam Long sessionId,
            @RequestParam Long equipmentId,
            @RequestParam Integer quantity
    ){
        evaluationService.createBorrowingRecord(sessionId, equipmentId, quantity);
        return "redirect:/lecturer/home";
    }

}
