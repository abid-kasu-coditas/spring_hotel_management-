package com.example.hotel_management.service.impl;

import com.example.hotel_management.entity.Insurance;
import com.example.hotel_management.exception.BadRequestException;
import com.example.hotel_management.exception.ResourceNotFoundException;
import com.example.hotel_management.repository.InsuranceRepository;
import com.example.hotel_management.service.InsuranceService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class InsuranceServiceImpl implements InsuranceService {

    private final InsuranceRepository insuranceRepository;

    @Override
    public Insurance createInsurance(Insurance insurance) {
        if (insuranceRepository.existsByPolicyNumber(insurance.getPolicyNumber())) {
            throw new BadRequestException("Insurance with policy number '" + insurance.getPolicyNumber() + "' already exists");
        }
        return insuranceRepository.save(insurance);
    }

    @Override
    @Transactional(readOnly = true)
    public Insurance getInsuranceById(Long id) {
        return insuranceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Insurance", id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<Insurance> getAllInsurances() {
        return insuranceRepository.findAll();
    }

    @Override
    public Insurance updateInsurance(Long id, Insurance insurance) {
        Insurance existing = getInsuranceById(id);
        existing.setPolicyNumber(insurance.getPolicyNumber());
        existing.setProvider(insurance.getProvider());
        existing.setValidUntil(insurance.getValidUntil());
        return insuranceRepository.save(existing);
    }

    @Override
    public void deleteInsurance(Long id) {
        Insurance insurance = getInsuranceById(id);
        insuranceRepository.delete(insurance);
    }
}
