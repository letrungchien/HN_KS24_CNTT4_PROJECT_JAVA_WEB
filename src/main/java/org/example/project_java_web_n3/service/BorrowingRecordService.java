package org.example.project_java_web_n3.service;

import lombok.RequiredArgsConstructor;
import org.example.project_java_web_n3.model.BorrowingDetail;
import org.example.project_java_web_n3.model.BorrowingRecord;
import org.example.project_java_web_n3.model.Equipment;
import org.example.project_java_web_n3.repository.BorrowingRecordRepository;
import org.example.project_java_web_n3.repository.EquipmentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BorrowingRecordService {

    private final BorrowingRecordRepository borrowingRecordRepository;
    private final EquipmentRepository equipmentRepository;
  public List<BorrowingRecord> getAll(){
      return  borrowingRecordRepository.findAll();
  }
    @Transactional
    public void confirmExport(Long recordId){

        BorrowingRecord record = borrowingRecordRepository
                .findById(recordId)
                .orElseThrow(() ->
                        new RuntimeException("Không tìm thấy phiếu mượn"));
        for(BorrowingDetail detail : record.getDetails()){

            Equipment equipment = equipmentRepository
                    .findById(detail.getEquipment().getId())
                    .orElseThrow(() ->
                            new RuntimeException("Không tìm thấy thiết bị"));

            if(equipment.getQuantity() < detail.getQuantity()){
                throw new RuntimeException(
                        "Thiết bị "
                                + equipment.getName()
                                + " không đủ tồn kho"
                );
            }
        }

        for(BorrowingDetail detail : record.getDetails()){

            Equipment equipment = equipmentRepository
                    .findById(detail.getEquipment().getId())
                    .orElseThrow();

            equipment.setQuantity(equipment.getQuantity() - detail.getQuantity());

            equipmentRepository.save(equipment);
        }

        record.setStatus("EXPORTED");

        borrowingRecordRepository.save(record);
    }
}