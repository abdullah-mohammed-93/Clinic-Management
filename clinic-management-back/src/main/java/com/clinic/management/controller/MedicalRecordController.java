package com.clinic.management.controller;

import com.clinic.management.entity.MedicalRecord;
import com.clinic.management.service.MedicalRecordService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/medical-records")
@RequiredArgsConstructor
public class MedicalRecordController {

 private final MedicalRecordService service;

 @GetMapping
 public List<MedicalRecord> all(
         @RequestHeader("X-User-Id") Long userId) {
  return service.getAll(userId);
 }

 @GetMapping("/{id}")
 public ResponseEntity<MedicalRecord> one(
         @PathVariable Long id,
         @RequestHeader("X-User-Id") Long userId) {
  MedicalRecord x = service.get(id, userId);
  return x == null
          ? ResponseEntity.notFound().build()
          : ResponseEntity.ok(x);
 }

 @GetMapping("/appointment/{appointmentId}")
 public ResponseEntity<MedicalRecord> byAppointment(
         @PathVariable Long appointmentId,
         @RequestHeader("X-User-Id") Long userId) {
  MedicalRecord x = service.byAppointment(appointmentId, userId);
  return x == null
          ? ResponseEntity.notFound().build()
          : ResponseEntity.ok(x);
 }

 @PostMapping
 public ResponseEntity<MedicalRecord> create(
         @RequestBody MedicalRecord x,
         @RequestHeader("X-User-Id") Long userId) {
  MedicalRecord d = service.create(x, userId);
  return d == null
          ? ResponseEntity.badRequest().build()
          : ResponseEntity.status(HttpStatus.CREATED).body(d);
 }

 @PutMapping("/{id}")
 public ResponseEntity<MedicalRecord> update(
         @PathVariable Long id,
         @RequestBody MedicalRecord x,
         @RequestHeader("X-User-Id") Long userId) {
  MedicalRecord d = service.update(id, x, userId);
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