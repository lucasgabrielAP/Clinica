package com.example.clinica_api.repository;

import com.example.clinica_api.entity.Appointment;
import com.example.clinica_api.entity.Feedback;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface FeedbackRepository extends JpaRepository<Feedback, Long> {
    
    Optional<Feedback> findByAppointment(Appointment appointment);
}

