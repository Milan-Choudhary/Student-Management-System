package com.example.student_management_system.controller;

import com.example.student_management_system.model.StudentModel;
import com.example.student_management_system.service.StudentService;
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
    public StudentModel addStudent(@RequestBody StudentModel student) {
        return service.addStudent(student);
    }

    //Display
    @GetMapping("/students")
    public List<StudentModel> getAllStudents() {
        return service.getAllStudents();
    }

    //Update student details
    @PutMapping("/update/{id}")
    public StudentModel updateStudent(@RequestBody StudentModel student, @PathVariable String id) {
        return  service.updateStudent(student, id);
    }

    //Delete

    @DeleteMapping("/delete/{id}")
    public String deleteStudentById(@PathVariable String id) {
        service.deleteStudentById(id);
        return "student deleted";
    }


}
