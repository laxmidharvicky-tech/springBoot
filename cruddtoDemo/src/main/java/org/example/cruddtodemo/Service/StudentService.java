package org.example.cruddtodemo.Service;

import org.example.cruddtodemo.Entity.Student;
import org.example.cruddtodemo.Repository.StudentRepository;
import org.springframework.stereotype.Service;

@Service
public class StudentService {
    private StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository){
        this.studentRepository=studentRepository;
    }

    public Student createStudent(Student studentReq){
      return   studentRepository.save(studentReq);
    }
}
