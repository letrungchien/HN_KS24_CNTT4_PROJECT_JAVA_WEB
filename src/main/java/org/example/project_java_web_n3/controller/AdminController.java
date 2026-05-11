package org.example.project_java_web_n3.controller;

import lombok.RequiredArgsConstructor;
import org.example.project_java_web_n3.service.BorrowingRecordService;
import org.example.project_java_web_n3.service.DeparmentService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/admin")
@RequiredArgsConstructor
public class AdminController {
    private final DeparmentService deparmentService;
    private final BorrowingRecordService borrowingRecordService;
    @GetMapping("/home")
    public String home(){
        return "admin_Home";
    }

    @GetMapping("/deparment")
    public String deparment(Model model){
        model.addAttribute("list",deparmentService.getAll());
        return "department";
    }
    @GetMapping("/list")
    public String list(Model model){

        model.addAttribute(
                "records",
                borrowingRecordService.getAll()
        );
        return "borrowingRecord";
    }
    @PostMapping("/confirm-export/{id}")
    public String confirmExport(@PathVariable Long id){

        borrowingRecordService.confirmExport(id);
        return "redirect:/admin/list";
    }
}
