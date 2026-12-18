package com.clinic.management.repository;
import com.clinic.management.entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;
public interface PatientRepository extends JpaRepository<Patient, Long> {
 List<Patient> findByUserId(Long userId);
 Optional<Patient> findByIdAndUserId(Long id, Long userId);
 boolean existsByEmailAndUserId(String email, Long userId);
}
