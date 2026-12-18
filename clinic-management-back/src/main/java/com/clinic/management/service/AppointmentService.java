package com.clinic.management.service;

import com.clinic.management.entity.*;
import com.clinic.management.enums.AppointmentStatus;
import com.clinic.management.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
@RequiredArgsConstructor
public class AppointmentService {

 private final AppointmentRepository repo;
 private final PatientRepository patients;
 private final DoctorRepository doctors;
 private final UserRepository users;

 public List<Appointment> getAll(Long uid) {
  return repo.findByUserId(uid);
 }

 public Appointment get(Long id, Long uid) {
  return repo.findByIdAndUserId(id, uid).orElse(null);
 }

 public List<Appointment> byPatient(Long id, Long uid) {
  return repo.findByPatientIdAndUserId(id, uid);
 }

 public List<Appointment> byDoctor(Long id, Long uid) {
  return repo.findByDoctorIdAndUserId(id, uid);
 }

 public Appointment create(Appointment x, Long uid) {
  User u = users.findById(uid).orElse(null);
  if (u == null
          || x.getPatient() == null || x.getPatient().getId() == null
          || x.getDoctor() == null || x.getDoctor().getId() == null
          || x.getAppointmentDate() == null
          || x.getAppointmentTime() == null) {
   return null;
  }

  Patient pt = patients.findByIdAndUserId(x.getPatient().getId(), uid).orElse(null);
  Doctor dr = doctors.findByIdAndUserId(x.getDoctor().getId(), uid).orElse(null);
  if (pt == null || dr == null) {
   return null;
  }

  boolean busy = repo.existsByDoctorIdAndAppointmentDateAndAppointmentTimeAndStatusNotAndUserId(
          dr.getId(),
          x.getAppointmentDate(),
          x.getAppointmentTime(),
          AppointmentStatus.CANCELLED,
          uid
  );
  if (busy) {
   return null;
  }

  x.setPatient(pt);
  x.setDoctor(dr);
  x.setUser(u);
  if (x.getStatus() == null) {
   x.setStatus(AppointmentStatus.PENDING);
  }

  return repo.save(x);
 }

 public Appointment update(Long id, Appointment x, Long uid) {
  Appointment a = get(id, uid);
  if (a == null) {
   return null;
  }

  if (x.getPatient() != null && x.getPatient().getId() != null) {
   Patient pt = patients.findByIdAndUserId(x.getPatient().getId(), uid).orElse(null);
   if (pt == null) {
    return null;
   }
   a.setPatient(pt);
  }

  if (x.getDoctor() != null && x.getDoctor().getId() != null) {
   Doctor dr = doctors.findByIdAndUserId(x.getDoctor().getId(), uid).orElse(null);
   if (dr == null) {
    return null;
   }
   a.setDoctor(dr);
  }

  if (x.getAppointmentDate() != null) {
   a.setAppointmentDate(x.getAppointmentDate());
  }
  if (x.getAppointmentTime() != null) {
   a.setAppointmentTime(x.getAppointmentTime());
  }
  if (x.getStatus() != null) {
   a.setStatus(x.getStatus());
  }

  if (a.getStatus() != AppointmentStatus.CANCELLED
          && repo.existsByDoctorIdAndAppointmentDateAndAppointmentTimeAndStatusNotAndIdNotAndUserId(
          a.getDoctor().getId(),
          a.getAppointmentDate(),
          a.getAppointmentTime(),
          AppointmentStatus.CANCELLED,
          a.getId(),
          uid
  )) {
   return null;
  }

  return repo.save(a);
 }

 public Appointment cancel(Long id, Long uid) {
  Appointment a = get(id, uid);
  if (a == null) {
   return null;
  }
  a.setStatus(AppointmentStatus.CANCELLED);
  return repo.save(a);
 }

 public boolean delete(Long id, Long uid) {
  Appointment a = get(id, uid);
  if (a == null) {
   return false;
  }
  repo.delete(a);
  return true;
 }
}