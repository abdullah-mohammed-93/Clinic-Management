package com.clinic.management.service;

import com.clinic.management.entity.*;
import com.clinic.management.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
@RequiredArgsConstructor
public class DoctorService {

 private final DoctorRepository repo;
 private final DepartmentRepository departments;
 private final UserRepository users;

 public List<Doctor> getAll(Long uid) {
  return repo.findByUserId(uid);
 }

 public Doctor get(Long id, Long uid) {
  return repo.findByIdAndUserId(id, uid).orElse(null);
 }

 public List<Doctor> byDepartment(Long did, Long uid) {
  return repo.findByDepartmentIdAndUserId(did, uid);
 }

 public Doctor create(Doctor x, Long uid) {
  User u = users.findById(uid).orElse(null);
  if (u == null
          || x.getDepartment() == null
          || x.getDepartment().getId() == null) {
   return null;
  }

  if (x.getEmail() != null
          && repo.existsByEmailAndUserId(x.getEmail(), uid)) {
   return null;
  }

  Department d = departments.findByIdAndUserId(x.getDepartment().getId(), uid).orElse(null);
  if (d == null) {
   return null;
  }

  x.setDepartment(d);
  x.setUser(u);
  return repo.save(x);
 }

 public Doctor update(Long id, Doctor x, Long uid) {
  Doctor d = get(id, uid);
  if (d == null
          || x.getDepartment() == null
          || x.getDepartment().getId() == null) {
   return null;
  }

  if (x.getEmail() != null
          && !x.getEmail().equals(d.getEmail())
          && repo.existsByEmailAndUserId(x.getEmail(), uid)) {
   return null;
  }

  Department dep = departments.findByIdAndUserId(x.getDepartment().getId(), uid).orElse(null);
  if (dep == null) {
   return null;
  }

  d.setName(x.getName());
  d.setEmail(x.getEmail());
  d.setPhone(x.getPhone());
  d.setConsultationFee(x.getConsultationFee());
  d.setDepartment(dep);
  return repo.save(d);
 }

 public boolean delete(Long id, Long uid) {
  Doctor x = get(id, uid);
  if (x == null) {
   return false;
  }
  repo.delete(x);
  return true;
 }
}