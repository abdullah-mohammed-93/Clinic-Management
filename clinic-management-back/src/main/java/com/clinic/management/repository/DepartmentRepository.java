package com.clinic.management.repository;
import com.clinic.management.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;
public interface DepartmentRepository extends JpaRepository<Department, Long> {
 List<Department> findByUserId(Long userId);
 Optional<Department> findByIdAndUserId(Long id, Long userId);
 boolean existsByNameAndUserId(String name, Long userId);
}
