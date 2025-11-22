package com.stemlink.tutor.model;

import com.stemlink.tutor.util.IdGenerator;

public class Student {
    private final String studentId;
    private String name;
    private String email;
    private static int totalStudents;
    private static int studentCounter =1;

    public Student(String name, String email) {
        this.name = name;
        this.email = email;
        this.studentId = IdGenerator.generateStudentId();
        totalStudents++;
        studentCounter++;
    }

    public String getDetails() {
        return "Student created: " + studentId + ", " + name + ", " + email;
    }

    public static int getTotalStudents() {
        return totalStudents;
    }
}
