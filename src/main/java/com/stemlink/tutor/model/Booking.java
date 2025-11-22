package com.stemlink.tutor.model;

import com.stemlink.tutor.util.IdGenerator;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Objects;

public class Booking {
    private final String bookingId;
    private final String studentId;
    private final String mentorId;
    private final String subject;
    private final LocalDateTime scheduledTime;
    private final int durationHours;
    private final LocalDateTime createdAt;
    private final String status;
    private final double price;



    public Booking(String studentId, String mentorId, String subject, LocalDateTime scheduledTime, int durationHours,double price) {
        this.studentId = studentId;
        this.mentorId = mentorId;
        this.subject = subject;
        this.scheduledTime = scheduledTime;
        this.durationHours = durationHours;
        this.price = price;
        this.bookingId = IdGenerator.generateBookingId();
        this.createdAt = LocalDateTime.now();
        this.status = "PENDING";
    }

    public String getBookingId() {
        return bookingId;
    }

    public String getStudentId() {
        return studentId;
    }

    public String getMentorId() {
        return mentorId;
    }

    public String getSubject() {
        return subject;
    }

    public LocalDateTime getScheduledTime() {
        return scheduledTime;
    }

    public int getDurationHours() {
        return durationHours;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public String getStatus() {
        return status;
    }

    public double getPrice() {
        return price;
    }

    public String getBookingDetails() {
        return "Booking ID: "+getBookingId()+"\nStudent: "+getStudentId()+" | Mentor: "+getMentorId()+"\nSubject: "+getSubject()+"\nScheduled: "+getScheduledTime().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"))+"\nDuration: "+getDurationHours()+" hours \nStatus: "+getStatus()+"\nCreated: "+getCreatedAt().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));
    }

    @Override
    public int hashCode() {
        return bookingId.hashCode();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;

        if (o == null || getClass() != o.getClass()) return false;

        Booking booking = (Booking) o;
        return Objects.equals(bookingId, booking.bookingId);
    }
}
