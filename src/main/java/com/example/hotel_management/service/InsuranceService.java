package com.example.hotel_management.service;

import com.example.hotel_management.entity.Insurance;

import java.util.List;

public interface InsuranceService {

    Insurance createInsurance(Insurance insurance);

    Insurance getInsuranceById(Long id);

    List<Insurance> getAllInsurances();

    Insurance updateInsurance(Long id, Insurance insurance);

    void deleteInsurance(Long id);
}
