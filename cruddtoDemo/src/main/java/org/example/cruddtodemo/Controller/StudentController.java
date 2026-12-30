package org.example.cruddtodemo.Controller;

import org.example.cruddtodemo.Entity.Student;
import org.example.cruddtodemo.Service.StudentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/students")
public class StudentController {
    private StudentService studentService;
    public StudentController(StudentService studentService){
        this.studentService = studentService;
    }

    //create

    public ResponseEntity<Student>create(@RequestBody Student student){
      Student studentResp =  studentService.createStudent(student);
     return ResponseEntity.ok(studentResp);
    }
}
