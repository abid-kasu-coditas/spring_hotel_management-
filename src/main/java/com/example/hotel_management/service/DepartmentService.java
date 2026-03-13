package com.example.hotel_management.service;

import com.example.hotel_management.entity.Department;

import java.util.List;

public interface DepartmentService {

    Department createDepartment(Department department);

    Department getDepartmentById(Long id);

    List<Department> getAllDepartments();

    Department updateDepartment(Long id, Department department);

    void deleteDepartment(Long id);

    Department assignHeadDoctor(Long departmentId, Long doctorId);

    Department addDoctorToDepartment(Long departmentId, Long doctorId);

    Department removeDoctorFromDepartment(Long departmentId, Long doctorId);
}
