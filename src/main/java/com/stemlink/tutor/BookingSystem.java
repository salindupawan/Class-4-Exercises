package com.stemlink.tutor;

import com.stemlink.tutor.model.Mentor;
import com.stemlink.tutor.model.Subject;
import com.stemlink.tutor.model.Student;
import com.stemlink.tutor.model.Booking;
import com.stemlink.tutor.util.MentorSchedule;

import java.text.DecimalFormat;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class BookingSystem {
    // Store created objects (in-memory)
    private static final List<Student> students = new ArrayList<>();
    private static final List<Mentor> mentors = new ArrayList<>();
    private static final List<Subject> subjects = new ArrayList<>();
    private static final List<Booking> bookings = new ArrayList<>();

    public static void main(String[] args) {
        System.out.println("╔════════════════════════════════════════╗");
        System.out.println("║   STEM Link Tutor Booking System     ║");
        System.out.println("╚════════════════════════════════════════╝\n");

        // 1. Initialize platform with subjects
        initializeSubjects();

        // 2. Register students and mentors
        registerUsers();

        // 3. Create bookings
        createBookings();

        // 4. Display system statistics
        displayStatistics();
    }

    private static void initializeSubjects() {
        System.out.println("📚 Initializing subjects...");
        // TODO: Create 5 different subjects
        // Example: new Subject("JAVA-01", "Core Java OOP", 40, "PROGRAMMING")
        Subject s1 = new Subject("JAVA-BASIC", "Core Java OOP", 40, "PROGRAMMING");
        subjects.add(s1);
        System.out.println(s1);

        Subject s2 = new Subject("JAVA-SE", "Standalone Application Development", 60, "PROGRAMMING");
        subjects.add(s2);
        System.out.println(s2);

        Subject s3 = new Subject("JAVA-EE", "Java Enterprise Edition", 90, "PROGRAMMING");
        subjects.add(s3);
        System.out.println(s3);

        Subject s4 = new Subject("JAVA-DESIGN-PATTERNS", "Advanced Design Patterns", 70, "PROGRAMMING");
        subjects.add(s4);
        System.out.println(s4);

        Subject s5 = new Subject("JAVA-DSA", "Data Structures and Algorithms", 80, "PROGRAMMING");
        subjects.add(s5);
        System.out.println(s5);
    }

    private static void registerUsers() {
        System.out.println("\n👥 Registering users...");
        // TODO: Create 3 students and 3 mentors
        Student stu1 = new Student("Salindu", "salindu@gmail.com");
        students.add(stu1);
        System.out.println(stu1.getDetails());

        Student stu2 = new Student("kasun", "kasun@gmail.com");
        students.add(stu2);
        System.out.println(stu2.getDetails());

        Student stu3 = new Student("nisal", "nisal@gmail.com");
        students.add(stu3);
        System.out.println(stu3.getDetails());

        Mentor m1 = new Mentor("bob", "bob@gmail.com", "JAVA", 1200);
        mentors.add(m1);
        System.out.println(m1.getDetails());

        Mentor m2 = new Mentor("alise", "alise@gmail.com", "PYTHON", 1400);
        mentors.add(m2);
        System.out.println(m2.getDetails());

        Mentor m3 = new Mentor("john", "john@gmail.com", "C++", 1000);
        mentors.add(m3);
        System.out.println(m3.getDetails());
    }

    private static void createBookings() {
        System.out.println("\n📅 Creating bookings...");
        // TODO: Create 5 different bookings
        // - At least one should fail validation
        // - Use different booking times and durations
        // - Calculate and display fees

        attemptBooking("STU-002","MEN-003","JAVA-SE",LocalDateTime.of(2025, 11, 28, 14, 0),3);
        attemptBooking("STU-002","MEN-001","JAVA-EE",LocalDateTime.of(2025, 11, 30, 14, 0),3);
        attemptBooking("STU-001","MEN-003","JAVA-BASIC",LocalDateTime.of(2025, 11, 5, 14, 0),3);
        attemptBooking("STU-001","MEN-002","JAVA-DSA",LocalDateTime.of(2025, 12, 12, 14, 0),2);
        attemptBooking("STU-003","MEN-002","JAVA-JAVA-DESIGN-PATTERNS",LocalDateTime.of(2025, 11, 24, 14, 0),7);
    }

    private static void displayStatistics() {
        System.out.println("\n📊 System Statistics");
        System.out.println("═══════════════════════════════════════");
        // TODO: Display:
        // - Total students registered
        System.out.println("Total Students: "+Student.getTotalStudents());
        // - Total mentors registered
        System.out.println("Total Mentors: "+Mentor.getTotalMentors());
        // - Total subjects available
        System.out.println("Total Subjects: "+Subject.getTotalSubjects());
        // - Total bookings created
        System.out.println("Total Bookings: "+bookings.size());

        double totalRevenue = 0;
        double totalDuration = 0;
        for(Booking booking : bookings) {
            totalRevenue += booking.getPrice();
            totalDuration += booking.getDurationHours();
        }
        // - Total revenue (sum of all booking fees)
        System.out.println("Total Revenue: LKR. "+((DecimalFormat) DecimalFormat.getInstance(Locale.US)).format(totalRevenue)+".00");
        // - Average booking duration
        System.out.println("Average Duration: "+String.format("%.1f",totalDuration/bookings.size())+" hours");
    }

    // Helper method to create and validate a booking
    private static void attemptBooking(
            String studentId,
            String mentorId,
            String subject,
            LocalDateTime scheduledTime,
            int duration
    ) {
        System.out.println("\n  Attempting booking:");
        System.out.println("    Student: " + studentId);
        System.out.println("    Mentor: " + mentorId);
        System.out.println("    Subject: " + subject);
        System.out.println("    Time: " + scheduledTime);
        System.out.println("    Duration: " + duration + " hours");

        // Validate
        if (!BookingValidator.isValidBookingTime(scheduledTime)) {
            System.out.println("    ❌ Invalid booking time (must be in future)");
            return;
        }

        if (!BookingValidator.isValidDuration(duration)) {
            System.out.println("    ❌ Invalid duration (must be 1-4 hours)");
            return;
        }

        if(!MentorSchedule.checkAvailability(mentorId,scheduledTime,duration)) {
            System.out.println("    ❌ Mentor has already been booked");
            return;
        }

        // Calculate fees
        double baseFee = FeeCalculator.calculateBaseFee("STANDARD", duration);
        double platformFee = FeeCalculator.calculatePlatformFee(baseFee);
        double total = baseFee + platformFee;

        // Create booking
        Booking booking = new Booking(studentId, mentorId, subject, scheduledTime, duration,total);
        bookings.add(booking);


        System.out.println("    ✅ Booking created: " + booking.getBookingId());
        System.out.println("    💰 Fees - Base: LKR " + baseFee +
                " | Platform: LKR " + platformFee +
                " | Total: LKR " + total);
    }
}

