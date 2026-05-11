package org.example.project_java_web_n3.controller;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.project_java_web_n3.dto.MentoringSessionDTO;
import org.example.project_java_web_n3.model.MentoringSession;
import org.example.project_java_web_n3.model.User;
import org.example.project_java_web_n3.service.LecturerService;
import org.example.project_java_web_n3.service.MentoringSessionService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/student")
@RequiredArgsConstructor
public class StudentController {

    private final MentoringSessionService mentoringSessionService;
    private final LecturerService lecturerService;
    @GetMapping("/home")
    public String home(HttpSession session, Model model) {

        User user = (User) session.getAttribute("user");

        if (user == null) {
            return "redirect:/";
        }

        model.addAttribute("sessionUser", user);
        return "student_Home";
    }
    @GetMapping("/booking")
    public String booking(Model model, HttpSession session) {
        User user = (User) session.getAttribute("user");

        if (user == null) {
            return "redirect:/";
        }
        model.addAttribute("sessionUser", user);
        model.addAttribute("mentoringSession", new MentoringSessionDTO());
        model.addAttribute("lecturers", lecturerService.getAllLecturer());

        return "booking";
    }
    @PostMapping("/booking")
    public String saveBooking(
            @Valid @ModelAttribute("mentoringSession") MentoringSessionDTO dto,
            BindingResult result,
            HttpSession session,
            Model model
    ) {

        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/";
        }

        if (result.hasErrors()) {
            model.addAttribute("sessionUser", user);
            model.addAttribute("lecturers", lecturerService.getAllLecturer());

            return "booking";
        }

        try {
            mentoringSessionService.createBooking(dto, user);

        } catch (RuntimeException e) {
            model.addAttribute("error", e.getMessage());

            model.addAttribute("sessionUser", user);
            model.addAttribute("lecturers", lecturerService.getAllLecturer());

            return "booking";
        }

        return "redirect:/student/booking?success";
    }
    @GetMapping("/history")
    public String history(
            HttpSession session,
            Model model
    ){
        User student = (User) session.getAttribute("user");

        List<MentoringSession> sessions = mentoringSessionService.findByStudent(student);
        model.addAttribute("sessions", sessions);
        return "student_history";
    }

    @GetMapping("/sessions")
    public String pendingSessions(Model model, HttpSession session) {

        User student = (User) session.getAttribute("user");

        List<MentoringSession> sessions =
                mentoringSessionService.findByStudent(student);

        sessions = sessions.stream()
                .filter(s -> "PENDING".equals(s.getStatus()))
                .toList();

        model.addAttribute("sessions", sessions);

        return "studentHistorySession";
    }
    @GetMapping("/confir/{id}")
    public String cancelSession(@PathVariable Long id){

        MentoringSession session = mentoringSessionService.findById(id);
        session.setStatus("CANCELLED");
        mentoringSessionService.save(session);
        return "redirect:/student/sessions";
    }

}
