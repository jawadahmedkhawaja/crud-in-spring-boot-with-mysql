package com.mark45.firstcrud.controller;

import com.mark45.firstcrud.entity.Student;
import com.mark45.firstcrud.service.StudentService;
import com.mark45.firstcrud.dto.StudentRequestDTO;
import com.mark45.firstcrud.dto.StudentResponseDTO;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    // student service
    private final StudentService studentService;

    //constructor
    public StudentController(StudentService studentService){
        this.studentService = studentService;
    }

    // create student
    @PostMapping("/create")
    public ResponseEntity<StudentResponseDTO> createStudent(@RequestBody StudentRequestDTO studentRequestDTO){

        StudentResponseDTO createdStudent
                = studentService.createStudent(studentRequestDTO);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(createdStudent);
    }

    @GetMapping("/get")
    public ResponseEntity<Student> getStudent(@RequestParam Long id){
        Student student = studentService.getStudent(id);

        if (student == null){
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(student);
    }

    @GetMapping("/getAll")
    public ResponseEntity<List<Student>> getStudent(){

        List<Student> students = studentService.getAllStudents();

        if (students.isEmpty()){
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(students);
    }

    @PutMapping("/update")
    public ResponseEntity<Student> updateStudent(@RequestParam Long id, @RequestBody Student student){
        Student updatedStudent = studentService.updateStudent(id, student);

        if (updatedStudent == null){
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(student);
    }

    @DeleteMapping("/delete")
    public ResponseEntity<String> deleteStudent(@RequestParam Long id){

        boolean isDeleted = studentService.deleteStudent(id);

        if (!isDeleted){
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok("Record Deleted!");

    }

    @PatchMapping("/delete")
    public ResponseEntity<String> deleteStudentSoftly(@RequestParam long id){
        boolean isDeleted = studentService.deleteStudentSoftly(id);

        if(!isDeleted){
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok("Record Deleted!");
    }
}
