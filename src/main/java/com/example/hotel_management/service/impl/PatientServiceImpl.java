package com.example.hotel_management.service.impl;

import com.example.hotel_management.entity.Insurance;
import com.example.hotel_management.entity.Patient;
import com.example.hotel_management.exception.BadRequestException;
import com.example.hotel_management.exception.ResourceNotFoundException;
import com.example.hotel_management.repository.InsuranceRepository;
import com.example.hotel_management.repository.PatientRepository;
import com.example.hotel_management.service.PatientService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class PatientServiceImpl implements PatientService {

    private final PatientRepository patientRepository;
    private final InsuranceRepository insuranceRepository;

    @Override
    public Patient createPatient(Patient patient) {
        if (patient.getEmail() != null && patientRepository.existsByEmail(patient.getEmail())) {
            throw new BadRequestException("Patient with email '" + patient.getEmail() + "' already exists");
        }
        return patientRepository.save(patient);
    }

    @Override
    @Transactional(readOnly = true)
    public Patient getPatientById(Long id) {
        return patientRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Patient", id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<Patient> getAllPatients() {
        return patientRepository.findAll();
    }

    @Override
    public Patient updatePatient(Long id, Patient patient) {
        Patient existing = getPatientById(id);
        existing.setName(patient.getName());
        existing.setGender(patient.getGender());
        existing.setBirthDate(patient.getBirthDate());
        existing.setEmail(patient.getEmail());
        existing.setBloodGroup(patient.getBloodGroup());
        return patientRepository.save(existing);
    }

    @Override
    public void deletePatient(Long id) {
        Patient patient = getPatientById(id);
        patientRepository.delete(patient);
    }

    @Override
    public Patient assignInsurance(Long patientId, Long insuranceId) {
        Patient patient = getPatientById(patientId);
        Insurance insurance = insuranceRepository.findById(insuranceId)
                .orElseThrow(() -> new ResourceNotFoundException("Insurance", insuranceId));
        patient.setInsurance(insurance);
        return patientRepository.save(patient);
    }
}
