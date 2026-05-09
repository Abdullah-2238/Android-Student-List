package com.example.studentlist;

public class Student {
    String name;
    String university;

    public Student(String name, String university) {
        this.name = name;
        this.university = university;
    }

    public String getName() {
        return name;
    }

    public String getUniversity() {
        return university;
    }
}