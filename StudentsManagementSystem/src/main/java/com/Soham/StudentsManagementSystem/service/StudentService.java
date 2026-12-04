package com.Soham.StudentsManagementSystem.service;

import java.util.List;
import com.Soham.StudentsManagementSystem.entity.Student;

public interface StudentService {

    List<Student> getAllStudents();

    void saveStudent(Student student);

    Student getStudentById(int id);

    void deleteStudent(int id);
}