package com.clinic.management.service;

import com.clinic.management.entity.*;
import com.clinic.management.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
@RequiredArgsConstructor
public class MedicalRecordService {

 private final MedicalRecordRepository repo;
 private final AppointmentRepository appointments;
 private final UserRepository users;

 public List<MedicalRecord> getAll(Long uid) {
  return repo.findByUserId(uid);
 }

 public MedicalRecord get(Long id, Long uid) {
  return repo.findByIdAndUserId(id, uid).orElse(null);
 }

 public MedicalRecord byAppointment(Long aid, Long uid) {
  return repo.findByAppointmentIdAndUserId(aid, uid).orElse(null);
 }

 public MedicalRecord create(MedicalRecord x, Long uid) {
  User u = users.findById(uid).orElse(null);
  if (u == null
          || x.getAppointment() == null
          || x.getAppointment().getId() == null) {
   return null;
  }

  Appointment a = appointments.findByIdAndUserId(x.getAppointment().getId(), uid).orElse(null);
  if (a == null
          || repo.existsByAppointmentIdAndUserId(a.getId(), uid)) {
   return null;
  }

  x.setAppointment(a);
  x.setUser(u);
  return repo.save(x);
 }

 public MedicalRecord update(Long id, MedicalRecord x, Long uid) {
  MedicalRecord d = get(id, uid);
  if (d == null) {
   return null;
  }

  d.setDiagnosis(x.getDiagnosis());
  d.setNotes(x.getNotes());
  d.setPrescription(x.getPrescription());
  d.setRecordDate(x.getRecordDate());
  return repo.save(d);
 }

 public boolean delete(Long id, Long uid) {
  MedicalRecord x = get(id, uid);
  if (x == null) {
   return false;
  }
  repo.delete(x);
  return true;
 }
}