package com.example.myfirstapp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import jakarta.validation.Valid;
import org.springframework.validation.BindingResult;

import java.util.List;

@Controller
public class HelloController {

    @Autowired
    private StudentRepository studentRepository;

    // 1. Show the public registration page for students (Unlocked by Spring Security)
    @GetMapping("/register")
    public String showPublicRegistrationPage() {
        return "register";
    }

    // 2. Show the Dashboard with Search functionality (Protected by Spring Security)
    @GetMapping("/view-students")
    public String showStudentPage(Model model, @RequestParam(name = "keyword", required = false) String keyword) {
        List<Student> list;

        if (keyword != null && !keyword.isEmpty()) {
            list = studentRepository.findByNameContainingIgnoreCase(keyword);
        } else {
            list = studentRepository.findAll();
        }

        model.addAttribute("students", list);
        model.addAttribute("keyword", keyword);
        return "index";
    }
    @PostMapping("/add-student")
    public String addStudentFromHello(@Valid @ModelAttribute Student student, BindingResult bindingResult, RedirectAttributes redirectAttributes) {

        // 1. Let Spring check the annotations (@Min, @NotBlank)
        if (bindingResult.hasErrors()) {
            // If age is 15, it triggers this block instead of crashing!
            redirectAttributes.addFlashAttribute("errorMessage", "Invalid data: Student must be at least 16 years old and all fields are required.");
            return "redirect:/view-students";
        }

        // 2. If no errors, save normally
        studentRepository.save(student);
        redirectAttributes.addFlashAttribute("successMessage", "Student added successfully!");
        return "redirect:/view-students";
    }

    // 4. Show the edit form with the student's current data
    @GetMapping("/edit-student/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid student Id:" + id));

        model.addAttribute("student", student);
        return "edit_student";
    }

    // 5. Save the updated student data
    @PostMapping("/update-student/{id}")
    public String updateStudent(@PathVariable Long id, @ModelAttribute Student student, RedirectAttributes redirectAttributes) {
        student.setId(id);
        studentRepository.save(student);

        // Add the success message
        redirectAttributes.addFlashAttribute("successMessage", "Student updated successfully!");

        return "redirect:/view-students";
    }

    // 6. Delete a student when the 'Delete' link is clicked
    @GetMapping("/delete-student/{id}")
    public String deleteStudentFromWeb(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        studentRepository.deleteById(id);

        // Add the success message
        redirectAttributes.addFlashAttribute("successMessage", "Student deleted successfully!");

        return "redirect:/view-students";
    }
}


