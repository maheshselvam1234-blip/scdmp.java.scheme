package com.project.model;

import jakarta.persistence.*;

@Entity
public class Scheme {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private int minAge;
    private int maxAge;
    private double maxIncome;
    private String category;
    private String occupation;
    private String state;

    @Column(length = 500)
    private String description;

    // Getters & Setters
}
