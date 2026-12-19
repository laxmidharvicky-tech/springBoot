package org.example.repository;

import org.example.entity.Student;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Repository
public class StudentRepository {
    private Map<Long, Student> studdb;

    public StudentRepository(){
        studdb = new HashMap<>();
    }
    public Student save(Student studentreq){
        studdb.put(studentreq.getId(),studentreq);
        return studentreq;
    }
    public Student findById(Long id){
        return studdb.get(id);
    }
    public List<Student> findAll(){
        return new ArrayList<>(studdb.values());
    }
}
