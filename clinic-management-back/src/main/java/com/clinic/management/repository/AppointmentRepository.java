package com.clinic.management.repository;

import com.clinic.management.entity.Appointment;
import com.clinic.management.enums.AppointmentStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.*;
import java.util.*;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {

 List<Appointment> findByUserId(Long userId);

 Optional<Appointment> findByIdAndUserId(Long id, Long userId);

 List<Appointment> findByPatientIdAndUserId(Long patientId, Long userId);

 List<Appointment> findByDoctorIdAndUserId(Long doctorId, Long userId);

 boolean existsByDoctorIdAndAppointmentDateAndAppointmentTimeAndStatusNotAndUserId(
         Long doctorId,
         LocalDate date,
         LocalTime time,
         AppointmentStatus status,
         Long userId
 );

 boolean existsByDoctorIdAndAppointmentDateAndAppointmentTimeAndStatusNotAndIdNotAndUserId(
         Long doctorId,
         LocalDate date,
         LocalTime time,
         AppointmentStatus status,
         Long id,
         Long userId
 );
}