package com.example.clinica_api.repository;

import com.example.clinica_api.entity.User;
import com.example.clinica_api.enums.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    
    Optional<User> findByCpf(String cpf);
    
    Optional<User> findByEmail(String email);
    
    List<User> findByRole(Role role);
}

