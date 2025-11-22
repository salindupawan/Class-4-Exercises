package com.stemlink.tutor;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Exercise4 {
    public static void main(String[] args) {
        System.out.println("=== Creating Different Session Requests ===\n");

        // 1. Simple session (only required fields)
        SessionRequest simple = new SessionRequest.Builder(
                "STU-001",
                "MEN-003",
                "Java Basics"
        ).build();

        System.out.println("1. Simple Session:");
        System.out.println(simple);
        System.out.println();

        // 2. Detailed session with notes and materials
        SessionRequest detailed = new SessionRequest.Builder(
                "STU-002",
                "MEN-005",
                "Spring Boot REST APIs"
        )
                .sessionNotes("Focus on exception handling and validation")
                .materialsNeeded(Arrays.asList("Laptop", "Spring Boot docs", "Postman"))
                .preferredTime(LocalDateTime.now().plusDays(3))
                .build();

        System.out.println("2. Detailed Session:");
        System.out.println(detailed);
        System.out.println();

        // 3. Urgent session
        SessionRequest urgent = new SessionRequest.Builder(
                "STU-003",
                "MEN-002",
                "Database Design"
        )
                .isUrgent(true)
                .preferredTime(LocalDateTime.now().plusDays(2))
                .sessionNotes("Need help before exam!")
                .build();

        System.out.println("3. Urgent Session:");
        System.out.println(urgent);
        System.out.println();

        // 4. Group session
        SessionRequest group = new SessionRequest.Builder(
                "STU-004",
                "MEN-001",
                "React Fundamentals"
        )
                .maxStudents(4)
                .materialsNeeded(Arrays.asList("Laptop", "VS Code", "Node.js installed"))
                .build();

        System.out.println("4. Group Session:");
        System.out.println(group);
        System.out.println();

        // 5. Test validation - try invalid group size
        try {
            SessionRequest invalid = new SessionRequest.Builder(
                    "STU-005",
                    "MEN-002",
                    "Advanced Java"
            )
                    .maxStudents(1) // Should be at least 2 for group
                    .build();
        } catch (IllegalArgumentException e) {
            System.out.println("5. Validation Test:");
            System.out.println("✅ Caught error: " + e.getMessage());
        }
    }
}


class SessionRequest {
    // Final fields
    private final String studentId;
    private final String mentorId;
    private final String subject;
    private final String sessionNotes;
    private final List<String> materialsNeeded;
    private final boolean isUrgent;
    private final LocalDateTime preferredTime;
    private final int maxStudents;

    // Private constructor
    private SessionRequest(Builder builder) {
        this.studentId = builder.studentId;
        this.mentorId = builder.mentorId;
        this.subject = builder.subject;
        this.sessionNotes = builder.sessionNotes;
        this.materialsNeeded = builder.materialsNeeded;
        this.isUrgent = builder.isUrgent;
        this.preferredTime = builder.preferredTime;
        this.maxStudents = builder.maxStudents;
    }

    // Getters only
    public String getStudentId() { return studentId; }

    public String getMentorId() {
        return mentorId;
    }

    public String getSubject() {
        return subject;
    }

    public String getSessionNotes() {
        return sessionNotes;
    }

    public List<String> getMaterialsNeeded() {
        return materialsNeeded;
    }

    public boolean isUrgent() {
        return isUrgent;
    }

    public LocalDateTime getPreferredTime() {
        return preferredTime;
    }

    public int getMaxStudents() {
        return maxStudents;
    }

    @Override
    public String toString() {
        return "com.stemlink.tutor.SessionRequest {" +
                "\n  studentId='" + studentId + '\'' +
                ",\n  mentorId='" + mentorId + '\'' +
                ",\n  subject='" + subject + '\'' +
                ",\n  sessionNotes='" + sessionNotes + '\'' +
                ",\n  materialsNeeded=" + materialsNeeded +
                ",\n  isUrgent=" + isUrgent +
                ",\n  preferredTime=" + preferredTime +
                ",\n  maxStudents=" + maxStudents +
                "\n}";
    }

    // Static nested Builder class
    public static class Builder {
        // Required parameters (final)
        private final String studentId;
        private final String mentorId;
        private final String subject;

        // Optional parameters (with defaults)
        private String sessionNotes = "";
        private List<String> materialsNeeded = new ArrayList<>();
        private boolean isUrgent = false;
        private LocalDateTime preferredTime = null;
        private int maxStudents = 1;

        // Constructor with required parameters
        public Builder(String studentId, String mentorId, String subject) {
            this.studentId = studentId;
            this.mentorId = mentorId;
            this.subject = subject;
        }

        // Fluent setter methods
        public Builder sessionNotes(String notes) {
            this.sessionNotes = notes;
            return this;
        }

        public Builder materialsNeeded(List<String> materialsNeeded) {
            this.materialsNeeded = materialsNeeded;
            return this;
        }

        public Builder isUrgent(boolean urgent) {
            isUrgent = urgent;
            return this;
        }

        public Builder preferredTime(LocalDateTime preferredTime) {
            this.preferredTime = preferredTime;
            return this;
        }

        public Builder maxStudents(int maxStudents) {
            this.maxStudents = maxStudents;
            return this;
        }

        // Build with validation
        public SessionRequest build() {
            if(this.subject.isEmpty()){
                throw new IllegalArgumentException("Subject cannot be empty");
            }

            if(this.maxStudents < 1 || (this.maxStudents > 1 && this.maxStudents < 2)){
                    throw new IllegalArgumentException("Group sessions must allow at least 2 students");
            }
            if(isUrgent){
                if(preferredTime == null){
                    throw new IllegalArgumentException("Preferred time cannot be null");
                }
                if(!preferredTime.isBefore(LocalDateTime.now().plusDays(7))){
                    throw new IllegalArgumentException("Preferred time must be before 7 days from now");
                }
            }
            return new SessionRequest(this);
        }
    }
}

