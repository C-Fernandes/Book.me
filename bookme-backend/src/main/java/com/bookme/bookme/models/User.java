package com.bookme.bookme.models;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

import com.bookme.bookme.enums.Role;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    @Column(unique = true)
    private String cpf;
    private String name;
    private String email;
    private String phone;
    private String password;
    private Role role;

    @OneToMany(mappedBy = "owner", orphanRemoval = true, cascade = CascadeType.ALL)
    Set<Store> stores = new HashSet<>();

    
}
