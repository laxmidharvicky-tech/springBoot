package org.example.cruddtodemo.Repository;

import org.example.cruddtodemo.Entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student,Long> {
}
