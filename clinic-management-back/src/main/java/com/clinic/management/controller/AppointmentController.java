package com.clinic.management.controller;

import com.clinic.management.entity.Appointment;
import com.clinic.management.service.AppointmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/appointments")
@RequiredArgsConstructor
public class AppointmentController {

 private final AppointmentService service;

 @GetMapping
 public List<Appointment> all(
         @RequestHeader("X-User-Id") Long userId) {
  return service.getAll(userId);
 }

 @GetMapping("/{id}")
 public ResponseEntity<Appointment> one(
         @PathVariable Long id,
         @RequestHeader("X-User-Id") Long userId) {
  Appointment x = service.get(id, userId);
  return x == null
          ? ResponseEntity.notFound().build()
          : ResponseEntity.ok(x);
 }

 @GetMapping("/patient/{patientId}")
 public List<Appointment> byPatient(
         @PathVariable Long patientId,
         @RequestHeader("X-User-Id") Long userId) {
  return service.byPatient(patientId, userId);
 }

 @GetMapping("/doctor/{doctorId}")
 public List<Appointment> byDoctor(
         @PathVariable Long doctorId,
         @RequestHeader("X-User-Id") Long userId) {
  return service.byDoctor(doctorId, userId);
 }

 @PostMapping
 public ResponseEntity<Appointment> create(
         @RequestBody Appointment x,
         @RequestHeader("X-User-Id") Long userId) {
  Appointment d = service.create(x, userId);
  return d == null
          ? ResponseEntity.badRequest().build()
          : ResponseEntity.status(HttpStatus.CREATED).body(d);
 }

 @PutMapping("/{id}")
 public ResponseEntity<Appointment> update(
         @PathVariable Long id,
         @RequestBody Appointment x,
         @RequestHeader("X-User-Id") Long userId) {
  Appointment d = service.update(id, x, userId);
  return d == null
          ? ResponseEntity.badRequest().build()
          : ResponseEntity.ok(d);
 }

 @PatchMapping("/{id}/cancel")
 public ResponseEntity<Appointment> cancel(
         @PathVariable Long id,
         @RequestHeader("X-User-Id") Long userId) {
  Appointment d = service.cancel(id, userId);
  return d == null
          ? ResponseEntity.notFound().build()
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