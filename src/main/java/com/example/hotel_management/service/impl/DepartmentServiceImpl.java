package com.example.hotel_management.service.impl;

import com.example.hotel_management.entity.Department;
import com.example.hotel_management.entity.Doctor;
import com.example.hotel_management.exception.BadRequestException;
import com.example.hotel_management.exception.ResourceNotFoundException;
import com.example.hotel_management.repository.DepartmentRepository;
import com.example.hotel_management.repository.DoctorRepository;
import com.example.hotel_management.service.DepartmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class DepartmentServiceImpl implements DepartmentService {

    private final DepartmentRepository departmentRepository;
    private final DoctorRepository doctorRepository;

    @Override
    public Department createDepartment(Department department) {
        return departmentRepository.save(department);
    }

    @Override
    @Transactional(readOnly = true)
    public Department getDepartmentById(Long id) {
        return departmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Department", id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<Department> getAllDepartments() {
        return departmentRepository.findAll();
    }

    @Override
    public Department updateDepartment(Long id, Department department) {
        Department existing = getDepartmentById(id);
        existing.setName(department.getName());
        return departmentRepository.save(existing);
    }

    @Override
    public void deleteDepartment(Long id) {
        Department department = getDepartmentById(id);
        departmentRepository.delete(department);
    }

    @Override
    public Department assignHeadDoctor(Long departmentId, Long doctorId) {
        Department department = getDepartmentById(departmentId);
        Doctor doctor = doctorRepository.findById(doctorId)
                .orElseThrow(() -> new ResourceNotFoundException("Doctor", doctorId));
        department.setHeadDoctor(doctor);
        return departmentRepository.save(department);
    }

    @Override
    public Department addDoctorToDepartment(Long departmentId, Long doctorId) {
        Department department = getDepartmentById(departmentId);
        Doctor doctor = doctorRepository.findById(doctorId)
                .orElseThrow(() -> new ResourceNotFoundException("Doctor", doctorId));

        if (doctor.getDepartments().contains(department)) {
            throw new BadRequestException("Doctor is already assigned to this department");
        }

        doctor.getDepartments().add(department);
        doctorRepository.save(doctor);
        return getDepartmentById(departmentId);
    }

    @Override
    public Department removeDoctorFromDepartment(Long departmentId, Long doctorId) {
        Department department = getDepartmentById(departmentId);
        Doctor doctor = doctorRepository.findById(doctorId)
                .orElseThrow(() -> new ResourceNotFoundException("Doctor", doctorId));

        doctor.getDepartments().remove(department);
        doctorRepository.save(doctor);
        return getDepartmentById(departmentId);
    }
}
