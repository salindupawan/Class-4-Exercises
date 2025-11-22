package com.stemlink.tutor;

public class Exercise1 {
    public static void main(String[] args) {
        Student alice = new Student("Alice Johnson", "alice@email.com");
        Student bobSmith = new Student("Bob Smith", "bob@email.com");
        Student carolWhite = new Student("Carol White", "carol@email.com");

        System.out.println(alice.getDetails());
        System.out.println(bobSmith.getDetails());
        System.out.println(carolWhite.getDetails());

        System.out.println("Total students registered: "+Student.getTotalStudents());;
    }
}

class Student {
    private final String studentId;
    private String name;
    private String email;
    private static int totalStudents;
    private static int studentCounter =1;

    public Student(String name, String email) {
        this.name = name;
        this.email = email;
        this.studentId = generateId();
        totalStudents++;
        studentCounter++;
    }

    private String generateId(){
        String format = String.format("%03d", studentCounter);
        return "STU-"+format;
    }

    public String getDetails() {
        return "Student created: " + studentId + ", " + name + ", " + email;
    }

    public static int getTotalStudents() {
        return totalStudents;
    }
}
