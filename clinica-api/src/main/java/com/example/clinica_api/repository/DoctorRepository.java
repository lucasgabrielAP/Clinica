package com.example.clinica_api.repository;

import com.example.clinica_api.entity.Doctor;
import com.example.clinica_api.entity.Specialty;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DoctorRepository extends JpaRepository<Doctor, Long> {
    
    List<Doctor> findBySpecialty(Specialty specialty);
    
    List<Doctor> findByHospital(String hospital);
    
    List<Doctor> findBySpecialtyId(Long specialtyId);
}

