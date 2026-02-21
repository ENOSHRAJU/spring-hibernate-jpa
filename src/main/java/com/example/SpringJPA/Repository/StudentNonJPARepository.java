package com.example.SpringJPA.Repository;

import com.example.SpringJPA.Model.Student;

import java.util.ArrayList;

public interface StudentNonJPARepository {
    ArrayList<Student> getStuds();
    Student getStud(int id);
    Student addStudent(Student stud);
    Student updateStudent(int id, Student stud);
    String deleteStudent(int id);
}
