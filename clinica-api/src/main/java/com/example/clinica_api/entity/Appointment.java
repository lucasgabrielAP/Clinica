package com.example.clinica_api.entity;

import com.example.clinica_api.enums.AppointmentStatus;
import com.example.clinica_api.enums.AppointmentType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "appointments")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Appointment {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne
    @JoinColumn(name = "patient_id")
    private User patient;
    
    @ManyToOne
    @JoinColumn(name = "doctor_id")
    private Doctor doctor;
    
    @Column(name = "datetime")
    private LocalDateTime datetime;
    
    @Enumerated(EnumType.STRING)
    @Column(length = 50)
    private AppointmentType type;
    
    @Enumerated(EnumType.STRING)
    @Column(length = 50)
    private AppointmentStatus status;
    
    @Column(name = "reminder_sent")
    private Boolean reminderSent = false;
    
    @Column(name = "queue_position")
    private Integer queuePosition = 0;
}

