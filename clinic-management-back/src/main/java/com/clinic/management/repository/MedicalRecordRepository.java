package com.clinic.management.repository;
import com.clinic.management.entity.MedicalRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;
public interface MedicalRecordRepository extends JpaRepository<MedicalRecord, Long> {
 List<MedicalRecord> findByUserId(Long userId);
 Optional<MedicalRecord> findByIdAndUserId(Long id, Long userId);
 Optional<MedicalRecord> findByAppointmentIdAndUserId(Long appointmentId, Long userId);
 boolean existsByAppointmentIdAndUserId(Long appointmentId, Long userId);
}
