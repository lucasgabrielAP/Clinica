package com.example.clinica_api.repository;

import com.example.clinica_api.entity.Appointment;
import com.example.clinica_api.entity.Doctor;
import com.example.clinica_api.entity.User;
import com.example.clinica_api.enums.AppointmentStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
    
    List<Appointment> findByPatient(User patient);
    
    List<Appointment> findByDoctor(Doctor doctor);
    
    List<Appointment> findByStatus(AppointmentStatus status);
    
    List<Appointment> findByDatetimeBetween(LocalDateTime start, LocalDateTime end);
    
    List<Appointment> findByPatientAndStatus(User patient, AppointmentStatus status);
    
    List<Appointment> findByDoctorAndStatus(Doctor doctor, AppointmentStatus status);
}

