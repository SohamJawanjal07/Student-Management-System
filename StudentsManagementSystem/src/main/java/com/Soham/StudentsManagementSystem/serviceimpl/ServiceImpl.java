package com.Soham.StudentsManagementSystem.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Soham.StudentsManagementSystem.entity.Student;
import com.Soham.StudentsManagementSystem.repository.StudentRepository;
import com.Soham.StudentsManagementSystem.service.StudentService;

@Service
public class ServiceImpl implements StudentService {

    @Autowired
    private StudentRepository studentRepository;

    // Display all students
    @Override
    public List<Student> getAllStudents() {

        return studentRepository.findAll();
    }

    // Add or Update student
    @Override
    public void saveStudent(Student student) {

        studentRepository.save(student);
    }

    // Get student by ID
    @Override
    public Student getStudentById(int id) {

        return studentRepository.findById(id).orElse(null);
    }

    // Delete student
    @Override
    public void deleteStudent(int id) {

        studentRepository.deleteById(id);
    }
}