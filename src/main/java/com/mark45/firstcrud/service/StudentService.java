package com.mark45.firstcrud.service;

import com.mark45.firstcrud.entity.Student;
import com.mark45.firstcrud.repository.StudentRepository;
import com.mark45.firstcrud.dto.StudentRequestDTO;
import com.mark45.firstcrud.dto.StudentResponseDTO;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    // student repo
    private final StudentRepository studentRepository;

    //constructor
    public StudentService(StudentRepository studentRepository){
        this.studentRepository = studentRepository;
    }

    // create student method
    public StudentResponseDTO createStudent(StudentRequestDTO studentRequestDTO) {

        // mapping DTO to entity
        Student student = mapToEntity(studentRequestDTO);

        // saving and returning response
        Student studentResp = studentRepository.save(student);

        // converting to DTO and returning
        return mapToDto(student);
    }

    // get all students
    public Student getStudent(Long id) {
        Optional<Student> student = studentRepository.findByIdAndDeletedIsFalse(id);
        return student.orElse(null);
    }

    // getting al students
    public List<Student> getAllStudents() {

        return studentRepository.findByDeletedIsFalse();
    }

    // updating student
    public Student updateStudent(Long id, Student student) {

        Optional<Student> existingStudent = studentRepository.findByIdAndDeletedIsFalse(id);

        if (existingStudent.isEmpty()){
            return null;
        }

        Student studentToSave = existingStudent.get();

        studentToSave.setName(student.getName()); // updating name
        studentToSave.setAge(student.getAge()); // updating age
        studentToSave.setEmail(student.getEmail()); // updating email
        studentToSave.setRollNo(student.getRollNo()); // updating roll no
        studentToSave.setSubject(student.getSubject()); // updating subject
        return studentRepository.save(studentToSave);
    }

    // hard deleting student
    public boolean deleteStudent(Long id) {
        boolean exists = studentRepository.existsById(id);

        if (!exists) return false;

        studentRepository.deleteById(id);

        return  true;
    }

    // soft deleting student
    public boolean deleteStudentSoftly(long id) {
        Optional<Student> student = studentRepository.findByIdAndDeletedIsFalse(id);

        if (student.isEmpty()) return  false;

        Student studentToSave = student.get();

        studentToSave.setDeleted(true); // updating deleted to true

        studentRepository.save(studentToSave);

        return true;
    }

    // ======================== UTILS ++++++++++++++++++++++++++
    private Student mapToEntity(StudentRequestDTO studentRequestDTO){
        // creating students
        Student student = new Student();

        // setting values
        student.setDeleted(false);
        student.setCreatedAt(LocalDateTime.now());
        student.setUpdatedAt(LocalDateTime.now());
        student.setName(studentRequestDTO.getName());
        student.setEmail(studentRequestDTO.getEmail());
        student.setAge(studentRequestDTO.getAge());
        student.setRollNo(studentRequestDTO.getRollNo());
        student.setSubject(studentRequestDTO.getSubject());

        // returning student
        return student;
    }

    private StudentResponseDTO mapToDto(Student student){

        // creating dto
        StudentResponseDTO studentResponseDTO = new StudentResponseDTO();

        // setting values
        studentResponseDTO.setId(student.getId());
        studentResponseDTO.setName(student.getName());
        studentResponseDTO.setEmail(student.getEmail());
        studentResponseDTO.setAge(student.getAge());
        studentResponseDTO.setRollNo(student.getRollNo());
        studentResponseDTO.setSubject(student.getSubject());
        studentResponseDTO.setCreatedAt(student.getCreatedAt());
        studentResponseDTO.setUpdatedAt(student.getUpdatedAt());
        studentResponseDTO.setMessage("Student Saved Successfully!");

        return studentResponseDTO;
    }
}
