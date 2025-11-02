package com.example.clinica_api.service;

import com.example.clinica_api.entity.Appointment;
import com.example.clinica_api.entity.Doctor;
import com.example.clinica_api.entity.User;
import com.example.clinica_api.enums.AppointmentStatus;
import com.example.clinica_api.repository.AppointmentRepository;
import com.example.clinica_api.repository.DoctorRepository;
import com.example.clinica_api.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AppointmentService {
    
    private final AppointmentRepository appointmentRepository;
    private final UserRepository userRepository;
    private final DoctorRepository doctorRepository;
    
    public List<Appointment> findAll() {
        return appointmentRepository.findAll();
    }
    
    public Optional<Appointment> findById(Long id) {
        return appointmentRepository.findById(id);
    }
    
    public List<Appointment> findByPatient(Long patientId) {
        User patient = userRepository.findById(patientId)
                .orElseThrow(() -> new RuntimeException("Paciente não encontrado com id: " + patientId));
        return appointmentRepository.findByPatient(patient);
    }
    
    public List<Appointment> findByDoctor(Long doctorId) {
        Doctor doctor = doctorRepository.findById(doctorId)
                .orElseThrow(() -> new RuntimeException("Médico não encontrado com id: " + doctorId));
        return appointmentRepository.findByDoctor(doctor);
    }
    
    public List<Appointment> findByStatus(AppointmentStatus status) {
        return appointmentRepository.findByStatus(status);
    }
    
    public List<Appointment> findByDateRange(LocalDateTime start, LocalDateTime end) {
        return appointmentRepository.findByDatetimeBetween(start, end);
    }
    
    @Transactional
    public Appointment save(Appointment appointment) {
        // Validar se paciente existe
        if (appointment.getPatient() != null && appointment.getPatient().getId() != null) {
            User patient = userRepository.findById(appointment.getPatient().getId())
                    .orElseThrow(() -> new RuntimeException("Paciente não encontrado"));
            appointment.setPatient(patient);
        }
        
        // Validar se médico existe
        if (appointment.getDoctor() != null && appointment.getDoctor().getId() != null) {
            Doctor doctor = doctorRepository.findById(appointment.getDoctor().getId())
                    .orElseThrow(() -> new RuntimeException("Médico não encontrado"));
            appointment.setDoctor(doctor);
        }
        
        if (appointment.getStatus() == null) {
            appointment.setStatus(AppointmentStatus.SCHEDULED);
        }
        
        return appointmentRepository.save(appointment);
    }
    
    @Transactional
    public Appointment update(Long id, Appointment appointmentDetails) {
        Appointment appointment = appointmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Agendamento não encontrado com id: " + id));
        
        if (appointmentDetails.getPatient() != null && appointmentDetails.getPatient().getId() != null) {
            User patient = userRepository.findById(appointmentDetails.getPatient().getId())
                    .orElseThrow(() -> new RuntimeException("Paciente não encontrado"));
            appointment.setPatient(patient);
        }
        
        if (appointmentDetails.getDoctor() != null && appointmentDetails.getDoctor().getId() != null) {
            Doctor doctor = doctorRepository.findById(appointmentDetails.getDoctor().getId())
                    .orElseThrow(() -> new RuntimeException("Médico não encontrado"));
            appointment.setDoctor(doctor);
        }
        
        if (appointmentDetails.getDatetime() != null) {
            appointment.setDatetime(appointmentDetails.getDatetime());
        }
        
        if (appointmentDetails.getType() != null) {
            appointment.setType(appointmentDetails.getType());
        }
        
        if (appointmentDetails.getStatus() != null) {
            appointment.setStatus(appointmentDetails.getStatus());
        }
        
        if (appointmentDetails.getReminderSent() != null) {
            appointment.setReminderSent(appointmentDetails.getReminderSent());
        }
        
        if (appointmentDetails.getQueuePosition() != null) {
            appointment.setQueuePosition(appointmentDetails.getQueuePosition());
        }
        
        return appointmentRepository.save(appointment);
    }
    
    @Transactional
    public void delete(Long id) {
        if (!appointmentRepository.existsById(id)) {
            throw new RuntimeException("Agendamento não encontrado com id: " + id);
        }
        appointmentRepository.deleteById(id);
    }
}

