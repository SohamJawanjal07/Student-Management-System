package com.Soham.StudentsManagementSystem.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.Soham.StudentsManagementSystem.entity.Student;
import com.Soham.StudentsManagementSystem.service.StudentService;

@org.springframework.stereotype.Controller
public class Controller {

    @Autowired
    private StudentService service;

    // Display all students
    @GetMapping("/")
    public String home(Model model) {

        model.addAttribute("students", service.getAllStudents());

        return "students";
    }

    // Show add student form
    @GetMapping("/students/new")
    public String addStudent(Model model) {

        model.addAttribute("student", new Student());

        return "student-form";
    }

    // Save student
    @PostMapping("/students/save")
    public String saveStudent(@ModelAttribute("student") Student student) {

        service.saveStudent(student);

        return "redirect:/";
    }

    // Show update form
    @GetMapping("/students/edit/{id}")
    public String editStudent(@PathVariable int id, Model model) {

        Student student = service.getStudentById(id);

        if (student == null) {
            return "redirect:/";
        }

        model.addAttribute("student", student);

        return "student-form";
    }

    // Delete student
    @PostMapping("/students/delete/{id}")
    public String deleteStudent(@PathVariable int id) {

        service.deleteStudent(id);

        return "redirect:/";
    }
}