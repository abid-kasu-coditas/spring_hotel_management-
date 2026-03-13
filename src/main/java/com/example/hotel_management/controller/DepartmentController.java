package com.example.hotel_management.controller;

import com.example.hotel_management.entity.Department;
import com.example.hotel_management.service.DepartmentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/departments")
@RequiredArgsConstructor
public class DepartmentController {

    private final DepartmentService departmentService;

    @PostMapping
    public ResponseEntity<Department> createDepartment(@Valid @RequestBody Department department) {
        return new ResponseEntity<>(departmentService.createDepartment(department), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Department> getDepartmentById(@PathVariable Long id) {
        return ResponseEntity.ok(departmentService.getDepartmentById(id));
    }

    @GetMapping
    public ResponseEntity<List<Department>> getAllDepartments() {
        return ResponseEntity.ok(departmentService.getAllDepartments());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Department> updateDepartment(@PathVariable Long id,
                                                       @Valid @RequestBody Department department) {
        return ResponseEntity.ok(departmentService.updateDepartment(id, department));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDepartment(@PathVariable Long id) {
        departmentService.deleteDepartment(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{departmentId}/head-doctor/{doctorId}")
    public ResponseEntity<Department> assignHeadDoctor(@PathVariable Long departmentId,
                                                       @PathVariable Long doctorId) {
        return ResponseEntity.ok(departmentService.assignHeadDoctor(departmentId, doctorId));
    }

    @PostMapping("/{departmentId}/doctors/{doctorId}")
    public ResponseEntity<Department> addDoctorToDepartment(@PathVariable Long departmentId,
                                                            @PathVariable Long doctorId) {
        return ResponseEntity.ok(departmentService.addDoctorToDepartment(departmentId, doctorId));
    }

    @DeleteMapping("/{departmentId}/doctors/{doctorId}")
    public ResponseEntity<Department> removeDoctorFromDepartment(@PathVariable Long departmentId,
                                                                  @PathVariable Long doctorId) {
        return ResponseEntity.ok(departmentService.removeDoctorFromDepartment(departmentId, doctorId));
    }
}
