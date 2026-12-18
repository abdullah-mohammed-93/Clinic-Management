package com.clinic.management.controller;

import com.clinic.management.entity.Doctor;
import com.clinic.management.service.DoctorService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/doctors")
@RequiredArgsConstructor
public class DoctorController {

 private final DoctorService service;

 @GetMapping
 public List<Doctor> all(
         @RequestHeader("X-User-Id") Long userId) {
  return service.getAll(userId);
 }

 @GetMapping("/{id}")
 public ResponseEntity<Doctor> one(
         @PathVariable Long id,
         @RequestHeader("X-User-Id") Long userId) {
  Doctor x = service.get(id, userId);
  return x == null
          ? ResponseEntity.notFound().build()
          : ResponseEntity.ok(x);
 }

 @GetMapping("/department/{departmentId}")
 public List<Doctor> byDepartment(
         @PathVariable Long departmentId,
         @RequestHeader("X-User-Id") Long userId) {
  return service.byDepartment(departmentId, userId);
 }

 @PostMapping
 public ResponseEntity<Doctor> create(
         @RequestBody Doctor x,
         @RequestHeader("X-User-Id") Long userId) {
  Doctor d = service.create(x, userId);
  return d == null
          ? ResponseEntity.badRequest().build()
          : ResponseEntity.status(HttpStatus.CREATED).body(d);
 }

 @PutMapping("/{id}")
 public ResponseEntity<Doctor> update(
         @PathVariable Long id,
         @RequestBody Doctor x,
         @RequestHeader("X-User-Id") Long userId) {
  Doctor d = service.update(id, x, userId);
  return d == null
          ? ResponseEntity.badRequest().build()
          : ResponseEntity.ok(d);
 }

 @DeleteMapping("/{id}")
 public ResponseEntity<Void> delete(
         @PathVariable Long id,
         @RequestHeader("X-User-Id") Long userId) {
  return service.delete(id, userId)
          ? ResponseEntity.noContent().build()
          : ResponseEntity.notFound().build();
 }
}