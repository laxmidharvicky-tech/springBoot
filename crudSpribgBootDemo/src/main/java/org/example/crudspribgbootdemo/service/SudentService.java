package org.example.crudspribgbootdemo.service;

import org.example.crudspribgbootdemo.entity.Student;
import org.example.crudspribgbootdemo.repository.StudentRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;
import java.util.Optional;

@Service
public class SudentService {

    private StudentRepository studentRepository;

    public SudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

public Student createStudent(Student studentReq){

	Student studentRes = studentRepository.save(studentReq);

    return studentRes;
}

public Student getStudent(Long id){
        Optional<Student> studeentResp = studentRepository.findById(id);
        if(studeentResp.isPresent()){
            return studeentResp.get();
        }
        return null;
}
public List<Student> getAllStudent(){
        List<Student> studentList=studentRepository.findAll();
        return studentList;
}
public Student updateStudent(Long id,Student studentReq){
        Optional<Student> existingStudent = studentRepository.findById(id);
        if(existingStudent.isEmpty()){
            return null;
        }

    Student studentToSave;
     studentToSave = existingStudent.get();
        studentToSave.setName(studentReq.getName());
        studentToSave.setAge(studentReq.getAge());
        studentToSave.setEmail(studentReq.getEmail());
        studentToSave.setRollno(studentReq.getRollno());
        studentToSave.setSubject(studentReq.getSubject());

        return studentRepository.save(studentToSave);
}

public boolean deleteStudent(Long id){
        Boolean isStudent = studentRepository.existsById(id);
        if(!isStudent) {
            return false;
        }
            studentRepository.deleteById(id);
            return true;
}
}
