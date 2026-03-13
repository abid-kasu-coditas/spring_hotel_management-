package com.example.hotel_management.service;

import com.example.hotel_management.entity.Appointment;

import java.util.List;

public interface AppointmentService {

    Appointment createAppointment(Appointment appointment, Long doctorId, Long patientId);

    Appointment getAppointmentById(Long id);

    List<Appointment> getAllAppointments();

    List<Appointment> getAppointmentsByPatientId(Long patientId);

    List<Appointment> getAppointmentsByDoctorId(Long doctorId);

    Appointment updateAppointment(Long id, Appointment appointment);

    void deleteAppointment(Long id);
}
