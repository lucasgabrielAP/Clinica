package com.example.clinica_api.service;

import com.example.clinica_api.entity.Specialty;
import com.example.clinica_api.repository.SpecialtyRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class SpecialtyService {
    
    private final SpecialtyRepository specialtyRepository;
    
    public List<Specialty> findAll() {
        return specialtyRepository.findAll();
    }
    
    public Optional<Specialty> findById(Long id) {
        return specialtyRepository.findById(id);
    }
    
    public Optional<Specialty> findByName(String name) {
        return specialtyRepository.findByName(name);
    }
    
    @Transactional
    public Specialty save(Specialty specialty) {
        return specialtyRepository.save(specialty);
    }
    
    @Transactional
    public Specialty update(Long id, Specialty specialtyDetails) {
        Specialty specialty = specialtyRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Especialidade não encontrada com id: " + id));
        
        specialty.setName(specialtyDetails.getName());
        
        return specialtyRepository.save(specialty);
    }
    
    @Transactional
    public void delete(Long id) {
        if (!specialtyRepository.existsById(id)) {
            throw new RuntimeException("Especialidade não encontrada com id: " + id);
        }
        specialtyRepository.deleteById(id);
    }
}

