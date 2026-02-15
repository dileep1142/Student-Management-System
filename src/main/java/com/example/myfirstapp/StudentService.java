package com.example.myfirstapp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
// <--- MAKE SURE THIS IMPORT IS HERE

@Service // <--- THIS IS REQUIRED!
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    public Student saveStudent(Student student) {
        return studentRepository.save(student);
    }
}
