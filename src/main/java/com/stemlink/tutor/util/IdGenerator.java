package com.stemlink.tutor.util;

public class IdGenerator {
    private static int studentCounter = 1;
    private static int mentorCounter = 1;
    private static int bookingCounter = 1;

    public static String generateStudentId(){
        String format = String.format("%03d", studentCounter++);
        return "STU-"+format;
    }
    public static String generateMentorId(){
        String format = String.format("%03d", mentorCounter++);
        return "MEN-"+format;
    }
    public static String generateBookingId(){
        String format = String.format("%03d", bookingCounter++);
        return "BK-"+format;
    }

    // Prevent instantiation
    private IdGenerator() {}
}
