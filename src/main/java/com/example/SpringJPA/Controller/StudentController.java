package com.example.SpringJPA.Controller;

import com.example.SpringJPA.Model.Student;
import com.example.SpringJPA.Service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
public class StudentController {

    @Autowired
    private StudentService service;

    @GetMapping("/students")
    public ArrayList<Student> getStudents() {
        return service.getStuds();
    }

    @GetMapping("/students/{id}")
    public Student getStudent(@PathVariable("id") int id) {
        return service.getStud(id);
    }

    @PostMapping("/students")
    public Student addStudent(@RequestBody Student stud) {
        return service.addStudent(stud);
    }

    @PutMapping("/Students/{id}")
    public Student updateStudent(@PathVariable("id") int id, @RequestBody Student stud) {
        return service.updateStudent(id,stud);
    }

    @DeleteMapping("/Students/{id}")
    public String deleteStudent(@PathVariable("id") int id) {
        return service.deleteStudent(id);
    } 
}
