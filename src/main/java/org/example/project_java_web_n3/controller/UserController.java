package org.example.project_java_web_n3.controller;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.example.project_java_web_n3.dto.UserDTO;
import org.example.project_java_web_n3.model.User;
import org.example.project_java_web_n3.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/")
public class UserController {
    @Autowired
    private UserService userService;
    @GetMapping("/register")
    public String register(Model model){
        model.addAttribute("userDTO",new UserDTO());
        return "register";
    }
    @PostMapping("/handleRegister")
    public String handleRegister(@Valid @ModelAttribute(name = "userDTO") UserDTO dto, BindingResult result){
        if (result.hasErrors()){
            return "register";
        }
        userService.register(dto);
        return "login";
    }
    @GetMapping("/")
    public String showLoginForm() {
        return "login";
    }

    @PostMapping("/login")
    public String login(@RequestParam String username,
                        @RequestParam String password,
                        HttpSession session,
                        Model model) {

        String result = userService.login(username, password, session);

        if ("FAIL".equals(result)) {
            model.addAttribute("error", "Sai tài khoản hoặc mật khẩu");
            return "login";
        }

        if ("ADMIN".equals(result)) {
            return "redirect:/admin/home";
        }

        if ("STUDENT".equals(result)) {
            return "redirect:/student/home";
        }

        if ("LECTURER".equals(result)) {
            return "redirect:/lecturer/home";
        }

        return "redirect:/";
    }

    @GetMapping("/profile")
    public String profile(HttpSession session, Model model) {

        User user = userService.getCurrentUser(session);
        if (user == null) {
            return "redirect:/";
        }
        model.addAttribute("user", user);
        return "profile";
    }

    @PostMapping("/profile/update")
    public String updateProfile(HttpSession session, @ModelAttribute User form) {

        userService.updateProfile(session, form);
        return "redirect:/profile";
    }

    @PostMapping("/do-logout")
    public String logout(HttpSession session){
        session.invalidate();
        return "redirect:/";
    }
}
