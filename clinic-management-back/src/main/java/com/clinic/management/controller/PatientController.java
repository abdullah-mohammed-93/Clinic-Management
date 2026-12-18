package com.clinic.management.controller;

import com.clinic.management.entity.Patient;
import com.clinic.management.service.PatientService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/patients")
@RequiredArgsConstructor
public class PatientController {

 private final PatientService service;

 @GetMapping
 public List<Patient> all(
         @RequestHeader("X-User-Id") Long userId) {
  return service.getAll(userId);
 }

 @GetMapping("/{id}")
 public ResponseEntity<Patient> one(
         @PathVariable Long id,
         @RequestHeader("X-User-Id") Long userId) {
  Patient x = service.get(id, userId);
  return x == null
          ? ResponseEntity.notFound().build()
          : ResponseEntity.ok(x);
 }

 @PostMapping
 public ResponseEntity<Patient> create(
         @RequestBody Patient x,
         @RequestHeader("X-User-Id") Long userId) {
  Patient d = service.create(x, userId);
  return d == null
          ? ResponseEntity.badRequest().build()
          : ResponseEntity.status(HttpStatus.CREATED).body(d);
 }

 @PutMapping("/{id}")
 public ResponseEntity<Patient> update(
         @PathVariable Long id,
         @RequestBody Patient x,
         @RequestHeader("X-User-Id") Long userId) {
  Patient d = service.update(id, x, userId);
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