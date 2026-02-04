package com.project.model;

import jakarta.persistence.*;

@Entity
public class UserProfile {

    @Id
    private Long userId;

    private int age;
    private double income;
    private String category;
    private String occupation;
    private String state;
    private String gender;

    // Getters & Setters
}
