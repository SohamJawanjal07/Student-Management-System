package com.Soham.StudentsManagementSystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.Soham.StudentsManagementSystem.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Integer> {

}