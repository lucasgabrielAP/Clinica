package com.example.clinica_api.service;

import com.example.clinica_api.entity.Appointment;
import com.example.clinica_api.entity.Feedback;
import com.example.clinica_api.repository.AppointmentRepository;
import com.example.clinica_api.repository.FeedbackRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class FeedbackService {
    
    private final FeedbackRepository feedbackRepository;
    private final AppointmentRepository appointmentRepository;
    
    public List<Feedback> findAll() {
        return feedbackRepository.findAll();
    }
    
    public Optional<Feedback> findById(Long id) {
        return feedbackRepository.findById(id);
    }
    
    public Optional<Feedback> findByAppointmentId(Long appointmentId) {
        Appointment appointment = appointmentRepository.findById(appointmentId)
                .orElseThrow(() -> new RuntimeException("Agendamento não encontrado com id: " + appointmentId));
        return feedbackRepository.findByAppointment(appointment);
    }
    
    @Transactional
    public Feedback save(Feedback feedback) {
        if (feedback.getAppointment() != null && feedback.getAppointment().getId() != null) {
            Appointment appointment = appointmentRepository.findById(feedback.getAppointment().getId())
                    .orElseThrow(() -> new RuntimeException("Agendamento não encontrado"));
            feedback.setAppointment(appointment);
        }
        
        return feedbackRepository.save(feedback);
    }
    
    @Transactional
    public Feedback update(Long id, Feedback feedbackDetails) {
        Feedback feedback = feedbackRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Feedback não encontrado com id: " + id));
        
        if (feedbackDetails.getAppointment() != null && feedbackDetails.getAppointment().getId() != null) {
            Appointment appointment = appointmentRepository.findById(feedbackDetails.getAppointment().getId())
                    .orElseThrow(() -> new RuntimeException("Agendamento não encontrado"));
            feedback.setAppointment(appointment);
        }
        
        if (feedbackDetails.getRating() != null) {
            feedback.setRating(feedbackDetails.getRating());
        }
        
        if (feedbackDetails.getComment() != null) {
            feedback.setComment(feedbackDetails.getComment());
        }
        
        return feedbackRepository.save(feedback);
    }
    
    @Transactional
    public void delete(Long id) {
        if (!feedbackRepository.existsById(id)) {
            throw new RuntimeException("Feedback não encontrado com id: " + id);
        }
        feedbackRepository.deleteById(id);
    }
}

