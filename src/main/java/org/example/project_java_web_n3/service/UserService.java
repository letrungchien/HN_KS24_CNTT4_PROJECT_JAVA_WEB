package org.example.project_java_web_n3.service;

import jakarta.servlet.http.HttpSession;
import org.example.project_java_web_n3.dto.UserDTO;
import org.example.project_java_web_n3.model.User;
import org.example.project_java_web_n3.repository.UserRepository;
import org.example.project_java_web_n3.utils.HashUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {
   @Autowired
    private  UserRepository userRepository;


    public void register(UserDTO dto) {
        try {
            User user = new User();

            user.setUsername(dto.getUsername());
            user.setPassword(HashUtil.hash(dto.getPassword()));

            user.setFull_name(dto.getFull_name());
            user.setEmail(dto.getEmail());
            user.setPhone(dto.getPhone());
            user.setRole("STUDENT");

            userRepository.save(user);

        } catch (Exception e) {
            throw new RuntimeException("Lỗi mã hóa password", e);
        }
    }


    public String login(String username, String password, HttpSession session) {

        try {
            User user = userRepository.findByUsername(username.trim())
                    .orElse(null);

            if (user == null) {
                return "FAIL";
            }

            String dbPassword = user.getPassword();
            String inputPassword = password.trim();

            String hashedInput = HashUtil.hash(inputPassword);


            if (dbPassword.equals(hashedInput)) {
                session.setAttribute("user", user);
                return user.getRole();
            }

            if (dbPassword.equals(inputPassword)) {
                session.setAttribute("user", user);
                return user.getRole();
            }
            return "FAIL";

        } catch (Exception e) {
            throw new RuntimeException("Login error", e);
        }
    }

    public User getCurrentUser(HttpSession session) {
        return (User) session.getAttribute("user");
    }

    public void updateProfile(HttpSession session, User form) {

        User sessionUser = getCurrentUser(session);
        if (sessionUser == null) return;

        User user = userRepository.findByUsername(sessionUser.getUsername())
                .orElse(null);

        if (user == null) return;

        user.setFull_name(form.getFull_name());
        user.setEmail(form.getEmail());
        user.setPhone(form.getPhone());

        userRepository.save(user);

        session.setAttribute("user", user);
    }
}


