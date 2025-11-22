package com.stemlink.tutor.model;

import java.util.Objects;

public final class Subject {
    private final String subjectCode;
    private final String title;
    private final int creditHours;
    private final String category; // "PROGRAMMING", "DATABASE", "WEB"
    private static int totalSubjects = 0;

    // Constructor, getters, equals, hashCode, toString

    public Subject(String subjectCode, String title, int creditHours, String category) {
        this.subjectCode = subjectCode;
        this.title = title;
        this.creditHours = creditHours;
        this.category = category;
        totalSubjects++;
    }

    public String getSubjectCode() {
        return subjectCode;
    }

    public String getTitle() {
        return title;
    }

    public int getCreditHours() {
        return creditHours;
    }

    public String getCategory() {
        return category;
    }

    public static int getTotalSubjects() {
        return totalSubjects;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Subject subject = (Subject) o;
        return creditHours == subject.creditHours && Objects.equals(subjectCode, subject.subjectCode) && Objects.equals(title, subject.title) && Objects.equals(category, subject.category);
    }

    @Override
    public int hashCode() {
        return Objects.hash(subjectCode, title, creditHours, category);
    }

    @Override
    public String toString() {
        return "Subject{" +
                "subjectCode='" + subjectCode + '\'' +
                ", title='" + title + '\'' +
                ", creditHours=" + creditHours +
                ", category='" + category + '\'' +
                '}';
    }
}
