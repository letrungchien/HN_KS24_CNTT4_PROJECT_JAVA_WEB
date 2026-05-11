package org.example.project_java_web_n3.service;

import lombok.RequiredArgsConstructor;
import org.example.project_java_web_n3.dto.EquipmentDTO;
import org.example.project_java_web_n3.model.Equipment;
import org.example.project_java_web_n3.repository.EquipmentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EquipmentService {

    private final EquipmentRepository repository;

    public List<Equipment> getAll() {
        return repository.findAll();
    }

    public Equipment getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Not found: " + id));
    }

    public Equipment save(EquipmentDTO dto) {
        Equipment e = new Equipment();
        e.setName(dto.getName());
        e.setQuantity(dto.getQuantity());
        e.setDescription(dto.getDescription());
        return repository.save(e);
    }

    public Equipment update(Long id, EquipmentDTO dto) {
        Equipment e = getById(id);

        e.setName(dto.getName());
        e.setQuantity(dto.getQuantity());
        e.setDescription(dto.getDescription());

        return repository.save(e);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}