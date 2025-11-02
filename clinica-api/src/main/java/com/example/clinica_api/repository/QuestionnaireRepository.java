package com.example.clinica_api.repository;

import com.example.clinica_api.entity.Appointment;
import com.example.clinica_api.entity.Questionnaire;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface QuestionnaireRepository extends JpaRepository<Questionnaire, Long> {
    
    Optional<Questionnaire> findByAppointment(Appointment appointment);
}

