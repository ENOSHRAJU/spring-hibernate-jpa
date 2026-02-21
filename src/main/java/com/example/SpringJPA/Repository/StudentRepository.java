package com.example.SpringJPA.Repository;

import com.example.SpringJPA.Model.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Integer> {

}
