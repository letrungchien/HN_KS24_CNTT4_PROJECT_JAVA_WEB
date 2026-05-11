package org.example.project_java_web_n3.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.project_java_web_n3.dto.EquipmentDTO;
import org.example.project_java_web_n3.model.Equipment;
import org.example.project_java_web_n3.service.EquipmentService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/equipments")
@RequiredArgsConstructor
public class EquipmentController {
    private final EquipmentService equipmentService;

    @GetMapping("/list")
    public String list(Model model){
        model.addAttribute("list",equipmentService.getAll());
        return "equipment_list";
    }

    @GetMapping("/add")
    public String add(Model model){
        model.addAttribute("equipmentDTO",new EquipmentDTO());
        return  "equipment_fromADD";
    }
    @PostMapping("/handleAdd")
    public String handleAdd(
            @Valid @ModelAttribute(name = "equipmentDTO") EquipmentDTO dto, BindingResult result
            ){
        if (result.hasErrors()){
            return "equipment_fromADD";
        }
        equipmentService.save(dto);
        return "redirect:/equipments/list";
    }
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        Equipment e = equipmentService.getById(id);

        EquipmentDTO dto = new EquipmentDTO();
        dto.setName(e.getName());
        dto.setQuantity(e.getQuantity());
        dto.setDescription(e.getDescription());

        model.addAttribute("equipmentDTO", dto);
        model.addAttribute("id", id);

        return "equipment_fromEdit";
    }


    @PostMapping("/handleEdit/{id}")
    public String handleEdit(
            @PathVariable Long id,
            @Valid @ModelAttribute("equipmentDTO") EquipmentDTO dto,
            BindingResult result
    ) {
        if (result.hasErrors()) {
            return "equipment_fromEdit";
        }
        equipmentService.update(id, dto);
        return "redirect:/equipments/list";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        equipmentService.delete(id);
        return "redirect:/equipments/list";
    }

}
