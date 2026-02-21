package com.example.SpringJPA.Model;

import jakarta.persistence.*;

@Entity
@Table(name="School")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Id")
    private int studentRollNo;

    @Column(name = "Name")
    private String studentName;

    @Column(name = "Class")
    private String studentClass;

    public Student() {}

    public Student(int rollNo, String name, String cls) {
        this.studentRollNo = rollNo;
        this.studentName = name;
        this.studentClass = cls;
    }

    public void setStudentRollNo(int rollNo) {
        this.studentRollNo = rollNo;
    }
    public int getStudentRollNo() {
        return this.studentRollNo;
    }

    public void setStudentName(String name) {
        this.studentName = name;
    }
    public String getStudentName() {
        return this.studentName;
    }

    public void setStudentClass(String cls) {
        this.studentClass = cls;
    }
    public String getStudentClass() {
        return this.studentClass;
    }
}
