package com.clinic.management.controller;

import com.clinic.management.entity.Department;
import com.clinic.management.service.DepartmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/departments")
@RequiredArgsConstructor
public class DepartmentController {

 private final DepartmentService service;

 @GetMapping
 public List<Department> all(
         @RequestHeader("X-User-Id") Long userId) {
  return service.getAll(userId);
 }

 @GetMapping("/{id}")
 public ResponseEntity<Department> one(
         @PathVariable Long id,
         @RequestHeader("X-User-Id") Long userId) {
  Department x = service.get(id, userId);
  return x == null
          ? ResponseEntity.notFound().build()
          : ResponseEntity.ok(x);
 }

 @PostMapping
 public ResponseEntity<Department> create(
         @RequestBody Department x,
         @RequestHeader("X-User-Id") Long userId) {
  Department d = service.create(x, userId);
  return d == null
          ? ResponseEntity.badRequest().build()
          : ResponseEntity.status(HttpStatus.CREATED).body(d);
 }

 @PutMapping("/{id}")
 public ResponseEntity<Department> update(
         @PathVariable Long id,
         @RequestBody Department x,
         @RequestHeader("X-User-Id") Long userId) {
  Department d = service.update(id, x, userId);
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