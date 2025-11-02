package com.example.clinica_api.service;

import com.example.clinica_api.entity.Appointment;
import com.example.clinica_api.entity.Questionnaire;
import com.example.clinica_api.repository.AppointmentRepository;
import com.example.clinica_api.repository.QuestionnaireRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class QuestionnaireService {
    
    private final QuestionnaireRepository questionnaireRepository;
    private final AppointmentRepository appointmentRepository;
    
    public List<Questionnaire> findAll() {
        return questionnaireRepository.findAll();
    }
    
    public Optional<Questionnaire> findById(Long id) {
        return questionnaireRepository.findById(id);
    }
    
    public Optional<Questionnaire> findByAppointmentId(Long appointmentId) {
        Appointment appointment = appointmentRepository.findById(appointmentId)
                .orElseThrow(() -> new RuntimeException("Agendamento não encontrado com id: " + appointmentId));
        return questionnaireRepository.findByAppointment(appointment);
    }
    
    @Transactional
    public Questionnaire save(Questionnaire questionnaire) {
        if (questionnaire.getAppointment() != null && questionnaire.getAppointment().getId() != null) {
            Appointment appointment = appointmentRepository.findById(questionnaire.getAppointment().getId())
                    .orElseThrow(() -> new RuntimeException("Agendamento não encontrado"));
            questionnaire.setAppointment(appointment);
        }
        
        return questionnaireRepository.save(questionnaire);
    }
    
    @Transactional
    public Questionnaire update(Long id, Questionnaire questionnaireDetails) {
        Questionnaire questionnaire = questionnaireRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Questionário não encontrado com id: " + id));
        
        if (questionnaireDetails.getAppointment() != null && questionnaireDetails.getAppointment().getId() != null) {
            Appointment appointment = appointmentRepository.findById(questionnaireDetails.getAppointment().getId())
                    .orElseThrow(() -> new RuntimeException("Agendamento não encontrado"));
            questionnaire.setAppointment(appointment);
        }
        
        if (questionnaireDetails.getAnswersJson() != null) {
            questionnaire.setAnswersJson(questionnaireDetails.getAnswersJson());
        }
        
        return questionnaireRepository.save(questionnaire);
    }
    
    @Transactional
    public void delete(Long id) {
        if (!questionnaireRepository.existsById(id)) {
            throw new RuntimeException("Questionário não encontrado com id: " + id);
        }
        questionnaireRepository.deleteById(id);
    }
}

