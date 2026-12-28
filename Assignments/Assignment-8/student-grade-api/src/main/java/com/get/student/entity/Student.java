package com.get.student.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "students")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private int marks;

    protected Student() {}

    public Student(String name, int marks) {
        this.name = name;
        this.marks = marks;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public int getMarks() { return marks; }
}