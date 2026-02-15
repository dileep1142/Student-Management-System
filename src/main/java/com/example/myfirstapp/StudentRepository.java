package com.example.myfirstapp;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
    // No extra code needed here; JpaRepository provides all the methods!
    List<Student> findByname(String name);
}

