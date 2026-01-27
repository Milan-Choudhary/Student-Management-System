package com.example.student_management_system.service;

import com.example.student_management_system.model.StudentModel;
import com.example.student_management_system.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    private final StudentRepository repository;

    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    //Create

    public StudentModel addStudent(StudentModel student) {
        return repository.save(student);
    }

    //Display

    public List<StudentModel> getAllStudents() {
        return repository.findAll();
    }

    //Update student details

    public StudentModel updateStudent(StudentModel student,String id) {
        StudentModel updateStudent = repository.findById(id).orElseThrow(() -> new RuntimeException("student not found"));
        updateStudent.setName(student.getName());//updating the name
        updateStudent.setEmail(student.getEmail());
        updateStudent.setAge(student.getAge());
        updateStudent.setPassword(student.getPassword());
        return repository.save(updateStudent);

    }


    //Delete the data

    public void deleteStudentById(String id) {
        repository.findById(id).orElseThrow(() -> new RuntimeException("student not found"));

    }








}
