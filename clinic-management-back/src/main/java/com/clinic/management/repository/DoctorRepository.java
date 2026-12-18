package com.clinic.management.repository;
import com.clinic.management.entity.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;
public interface DoctorRepository extends JpaRepository<Doctor, Long> {
 List<Doctor> findByUserId(Long userId);
 Optional<Doctor> findByIdAndUserId(Long id, Long userId);
 List<Doctor> findByDepartmentIdAndUserId(Long departmentId, Long userId);
 boolean existsByEmailAndUserId(String email, Long userId);
}
