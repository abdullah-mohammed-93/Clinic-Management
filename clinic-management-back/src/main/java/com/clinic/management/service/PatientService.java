package com.clinic.management.service;

import com.clinic.management.entity.*;
import com.clinic.management.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
@RequiredArgsConstructor
public class PatientService {

 private final PatientRepository repo;
 private final UserRepository users;

 public List<Patient> getAll(Long uid) {
  return repo.findByUserId(uid);
 }

 public Patient get(Long id, Long uid) {
  return repo.findByIdAndUserId(id, uid).orElse(null);
 }

 public Patient create(Patient x, Long uid) {
  User u = users.findById(uid).orElse(null);
  if (u == null) {
   return null;
  }

  if (x.getEmail() != null
          && repo.existsByEmailAndUserId(x.getEmail(), uid)) {
   return null;
  }

  x.setUser(u);
  return repo.save(x);
 }

 public Patient update(Long id, Patient x, Long uid) {
  Patient d = get(id, uid);
  if (d == null) {
   return null;
  }

  if (x.getEmail() != null
          && !x.getEmail().equals(d.getEmail())
          && repo.existsByEmailAndUserId(x.getEmail(), uid)) {
   return null;
  }

  d.setName(x.getName());
  d.setEmail(x.getEmail());
  d.setPhone(x.getPhone());
  d.setAge(x.getAge());
  d.setGender(x.getGender());
  return repo.save(d);
 }

 public boolean delete(Long id, Long uid) {
  Patient x = get(id, uid);
  if (x == null) {
   return false;
  }
  repo.delete(x);
  return true;
 }
}