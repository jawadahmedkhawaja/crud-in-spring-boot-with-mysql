package com.mark45.firstcrud.Service;

import com.mark45.firstcrud.Entity.Student;
import com.mark45.firstcrud.Repository.StudentRepository;
import org.springframework.stereotype.Service;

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
    public Student createStudent(Student student) {

        // setting deleted to false
        student.setDeleted(false);

        // saving and returning response
        return studentRepository.save(student);
    }

    // get all students
    public Student getStudent(Long id) {
        Optional<Student> student = studentRepository.findByIdAndDeletedIsFalse(id);
        return student.orElse(null);
    }

    // getting al students
    public List<Student> getAllStudents() {

        return studentRepository.findDeleteByDeletedIsFalse();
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
}
