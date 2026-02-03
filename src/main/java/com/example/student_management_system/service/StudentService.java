package com.example.student_management_system.service;

import com.example.student_management_system.data_transfer_object.StudentRequestDTO;
import com.example.student_management_system.data_transfer_object.StudentResponseDTO;
import com.example.student_management_system.exception.StudentNotFoundException;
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

    //public StudentModel addStudent(StudentModel student) {
      //  return repository.save(student);
    //}

    public StudentResponseDTO addStudent(StudentRequestDTO dto) {
        // 1. Map DTO to Model
        StudentModel student = new StudentModel();
        student.setName(dto.getName());
        student.setEmail(dto.getEmail());
        student.setAge(dto.getAge());
        student.setPassword(dto.getPassword());

        // 2. Save to Repository
        StudentModel savedStudent = repository.save(student);

        // 3. Map Saved Model to ResponseDTO
        return new StudentResponseDTO(
                savedStudent.getId(),
                savedStudent.getName(),
                savedStudent.getAge(),
                savedStudent.getEmail()
        );
    }

    /*
    Display
    public List<StudentModel> getAllStudents() {
    return repository.findAll();
    }
    */

    public List<StudentResponseDTO> getAllStudents() {
        return repository.findAll()
                .stream()
                .map(s -> new StudentResponseDTO(
                        s.getId(),
                        s.getName(),
                        s.getAge(),
                        s.getEmail()
                )).toList();
    }


    //Update student details

    /*
    public StudentModel updateStudent(StudentModel student,String id) {
        StudentModel updateStudent = repository.findById(id).orElseThrow(() -> new RuntimeException("student not found"));
        updateStudent.setName(student.getName());//updating the name
        updateStudent.setEmail(student.getEmail());
        updateStudent.setAge(student.getAge());
        updateStudent.setPassword(student.getPassword());
        return repository.save(updateStudent);

    }
     */

    public StudentResponseDTO updateStudent(StudentRequestDTO student,String id) {
        StudentModel updateStudent = repository.findById(id).orElseThrow(() -> new RuntimeException("student not found"));
        updateStudent.setName(student.getName());
        updateStudent.setEmail(student.getEmail());
        updateStudent.setAge(student.getAge());
        updateStudent.setPassword(student.getPassword());
        StudentModel savedStudent = repository.save(updateStudent);
        return new StudentResponseDTO(
                savedStudent.getId(),
                savedStudent.getName(),
                savedStudent.getAge(),
                savedStudent.getEmail()

        );
    }


    //Delete the data
    /*
    public void deleteStudentById(String id) {
        repository.deleteById(id);
    }
     */

    // --- Delete (with existence validation) ---
    public void deleteStudentById(String id) {
        if (!repository.existsById(id)) {
            throw new StudentNotFoundException("Delete failed: Student not found with ID: " + id);
        }
        repository.deleteById(id);
    }





}
