package com.example.SpringJPA.Service;

import com.example.SpringJPA.Model.Student;
import com.example.SpringJPA.Repository.StudentNonJPARepository;
import com.example.SpringJPA.Repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class StudentService implements StudentNonJPARepository {

    @Autowired
    private StudentRepository repository;

    public ArrayList<Student> getStuds() {
        List<Student> studentList = repository.findAll();
        return new ArrayList<>(studentList);
    }

    public Student getStud(int id) {
        try {
            Student stud = repository.findById(id).get();
            return stud;
        } catch(Exception e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
    }

    public Student addStudent(Student stud) {
        repository.
        repository.save(stud);
        return stud;
    }

    @Override
    public Student updateStudent(int id, Student stud) {
        try {
            if(stud.getStudentName() != null) {
                stud.setStudentName(stud.getStudentName());
            }
            if(stud.getStudentClass() != null) {
                stud.setStudentClass(stud.getStudentClass());
            }
            repository.save(stud);
            return stud;
        } catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
    }

    @Override
    public String deleteStudent(int id) {
        try {
            Student stud = getStud(id);
            System.out.println(stud.getStudentName());
            repository.deleteById(id);
            return "Deleted Successfully: "+ id;
        } catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
    }
}
