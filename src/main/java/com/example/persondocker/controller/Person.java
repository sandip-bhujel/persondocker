package com.example.persondocker.controller;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

import java.time.OffsetDateTime;
import java.util.UUID;

@Entity
@Table(name = "persons")
@Data
public class Person {

    @Id
    private UUID id;

    @Column(nullable = false, unique = true)
    private  String email;

    @Column(nullable = false,name = "created_at")
    private OffsetDateTime createdAt;

}
