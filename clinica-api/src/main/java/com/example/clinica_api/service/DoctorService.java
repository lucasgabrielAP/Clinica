package com.example.clinica_api.service;

import com.example.clinica_api.entity.Doctor;
import com.example.clinica_api.entity.Specialty;
import com.example.clinica_api.repository.DoctorRepository;
import com.example.clinica_api.repository.SpecialtyRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class DoctorService {
    
    private final DoctorRepository doctorRepository;
    private final SpecialtyRepository specialtyRepository;
    
    public List<Doctor> findAll() {
        return doctorRepository.findAll();
    }
    
    public Optional<Doctor> findById(Long id) {
        return doctorRepository.findById(id);
    }
    
    public List<Doctor> findBySpecialtyId(Long specialtyId) {
        return doctorRepository.findBySpecialtyId(specialtyId);
    }
    
    public List<Doctor> findByHospital(String hospital) {
        return doctorRepository.findByHospital(hospital);
    }
    
    @Transactional
    public Doctor save(Doctor doctor) {
        // Validar se especialidade existe
        if (doctor.getSpecialty() != null && doctor.getSpecialty().getId() != null) {
            Specialty specialty = specialtyRepository.findById(doctor.getSpecialty().getId())
                    .orElseThrow(() -> new RuntimeException("Especialidade não encontrada"));
            doctor.setSpecialty(specialty);
        }
        
        return doctorRepository.save(doctor);
    }
    
    @Transactional
    public Doctor update(Long id, Doctor doctorDetails) {
        Doctor doctor = doctorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Médico não encontrado com id: " + id));
        
        doctor.setName(doctorDetails.getName());
        
        // Atualizar especialidade se fornecida
        if (doctorDetails.getSpecialty() != null && doctorDetails.getSpecialty().getId() != null) {
            Specialty specialty = specialtyRepository.findById(doctorDetails.getSpecialty().getId())
                    .orElseThrow(() -> new RuntimeException("Especialidade não encontrada"));
            doctor.setSpecialty(specialty);
        }
        
        doctor.setHospital(doctorDetails.getHospital());
        
        return doctorRepository.save(doctor);
    }
    
    @Transactional
    public void delete(Long id) {
        if (!doctorRepository.existsById(id)) {
            throw new RuntimeException("Médico não encontrado com id: " + id);
        }
        doctorRepository.deleteById(id);
    }
}

