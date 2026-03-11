package com.example.myfirstapp;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
    // No extra code needed here; JpaRepository provides all the methods!
    // This finds any student whose name contains the keyword, ignoring case!
    List<Student> findByNameContainingIgnoreCase(String keyword);
}

