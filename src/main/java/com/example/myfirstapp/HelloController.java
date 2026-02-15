package com.example.myfirstapp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Controller // Use @Controller to return the HTML index page
public class HelloController {

    @Autowired
    private StudentRepository studentRepository;

    // 1. Show the Dashboard with the list of students
    @GetMapping("/view-students")
    public String showStudentPage(Model model) {
        List<Student> list = studentRepository.findAll();
        // The key "students" must match the th:each="${students}" in HTML
        model.addAttribute("students", list);
        return "index";
    }

    // 2. Add a new student from the HTML form
    @PostMapping("/add-student")
    public String addStudentFromHello(@ModelAttribute Student student) {
        studentRepository.save(student);
        return "redirect:/view-students"; // Refresh the page to show new data
    }

    // 3. Delete a student when the 'Delete' link is clicked
    @GetMapping("/delete-student/{id}")
    public String deleteStudentFromWeb(@PathVariable Long id) {
        studentRepository.deleteById(id);
        return "redirect:/view-students"; // Refresh the page after deleting
    }
}




