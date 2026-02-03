package com.example.student_management_system.controller;

import com.example.student_management_system.data_transfer_object.StudentRequestDTO;
import com.example.student_management_system.data_transfer_object.StudentResponseDTO;
import com.example.student_management_system.model.StudentModel;
import com.example.student_management_system.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class StudentController {

    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    //Create API

    @PostMapping("/add-student")
    public StudentResponseDTO addStudent(@Valid @RequestBody StudentRequestDTO student) {
        return service.addStudent(student);
    }

    //Display
    @GetMapping("/students")
    public List<StudentResponseDTO> getAllStudents() {
        return service.getAllStudents();
    }

    //Update student details
    @PutMapping("/update/{id}")
    public StudentResponseDTO updateStudent(@Valid @RequestBody StudentRequestDTO student, @PathVariable String id) {
        return  service.updateStudent(student, id);
    }

    //Delete

    @DeleteMapping("/delete/{id}")
    public String deleteStudentById(@PathVariable String id) {
        service.deleteStudentById(id);
        return "student deleted";
    }


}
