package com.stemlink.tutor.model;

import com.stemlink.tutor.util.IdGenerator;

public class Mentor {
    private final String mentorId;
    private final String name;
    private final String email;
    private final String specialization ;
    private final double hourlyRate ;
    private double rating  ;
    private static int totalMentors;
    private static int mentorCounter =1;

    public Mentor(String name, String email,String specialization, double hourlyRate) {
        this.name = name;
        this.email = email;
        this.specialization = specialization;
        this.hourlyRate = hourlyRate;
        this.rating = 5.0;
        this.mentorId = IdGenerator.generateMentorId();
        totalMentors++;
        mentorCounter++;
    }

    public String getDetails() {
        return "Mentor created: " + mentorId + ", " + name + ", " + email+ ", " + specialization+ ", " + hourlyRate+ ", " + rating;
    }

    public static int getTotalMentors() {
        return totalMentors;
    }
}
