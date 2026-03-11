package com.example.myfirstapp;

import jakarta.persistence.*;// Use javax.persistence if using older Spring Boot
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "students")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Name cannot be empty")
    private String name;

    @Min(value = 16, message = "Student must be at least 16 years old")
    private int age;

    @NotBlank(message = "Course is required")
    private String skill;

    // Default Constructor
    public Student() {
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public String getSkill() { return skill; }
    public void setSkill(String skill) { this.skill = skill; }
}