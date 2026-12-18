package com.clinic.management.service;

import com.clinic.management.entity.*;
import com.clinic.management.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
@RequiredArgsConstructor
public class DepartmentService {

 private final DepartmentRepository repo;
 private final UserRepository users;

 public List<Department> getAll(Long uid) {
  return repo.findByUserId(uid);
 }

 public Department get(Long id, Long uid) {
  return repo.findByIdAndUserId(id, uid).orElse(null);
 }

 public Department create(Department d, Long uid) {
  User u = users.findById(uid).orElse(null);
  if (u == null
          || d.getName() == null
          || repo.existsByNameAndUserId(d.getName(), uid)) {
   return null;
  }

  d.setUser(u);
  return repo.save(d);
 }

 public Department update(Long id, Department x, Long uid) {
  Department d = get(id, uid);
  if (d == null || x.getName() == null) {
   return null;
  }

  if (!d.getName().equals(x.getName())
          && repo.existsByNameAndUserId(x.getName(), uid)) {
   return null;
  }

  d.setName(x.getName());
  d.setDescription(x.getDescription());
  return repo.save(d);
 }

 public boolean delete(Long id, Long uid) {
  Department d = get(id, uid);
  if (d == null) {
   return false;
  }
  repo.delete(d);
  return true;
 }
}