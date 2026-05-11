package org.example.project_java_web_n3.repository;

import org.example.project_java_web_n3.model.BorrowingRecord;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BorrowingRecordRepository extends JpaRepository<BorrowingRecord,Long> {
}
