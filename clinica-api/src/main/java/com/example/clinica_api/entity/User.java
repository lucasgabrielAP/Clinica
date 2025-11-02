package com.example.clinica_api.entity;

import com.example.clinica_api.enums.Role;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "users")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class User {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(length = 200)
    private String name;
    
    @Column(length = 20)
    private String cpf;
    
    @Column(length = 150)
    private String email;
    
    @Column(length = 50)
    private String phone;
    
    @Enumerated(EnumType.STRING)
    @Column(length = 50)
    private Role role;
}

