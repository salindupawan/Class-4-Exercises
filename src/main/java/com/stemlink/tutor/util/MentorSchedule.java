package com.stemlink.tutor.util;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Arrays;
import java.util.List;

class AvailabilitySlot {
    final LocalDateTime startTime;
    final LocalDateTime endTime;
    final String mentorId;

    public AvailabilitySlot(String mentorId, LocalDateTime startTime, LocalDateTime endTime) {
        this.mentorId = mentorId;
        this.startTime = startTime;
        this.endTime = endTime;
    }
}

public class MentorSchedule {
    private static final List<AvailabilitySlot> MENTOR_SCHEDULE;

    static {
        // Define availability based on DayOfWeek and LocalTime
        MENTOR_SCHEDULE = Arrays.asList(
                // MEN-001 is available every Monday 9 AM - 12 PM
                new AvailabilitySlot("MEN-001",  LocalDateTime.of(2025, 11, 30, 10, 0), LocalDateTime.of(2025, 11, 30, 18, 0)),

                // MEN-003 is available every Tuesday 10 AM - 1 PM
                new AvailabilitySlot("MEN-003", LocalDateTime.of(2025, 11, 28, 9, 0),LocalDateTime.of(2025, 11, 28, 18, 0)),

                // MEN-005 is available every Wednesday 3 PM - 5 PM
                new AvailabilitySlot("MEN-002", LocalDateTime.of(2025, 11, 27, 11, 0),LocalDateTime.of(2025, 11, 28, 14, 0))
        );
    }

    public static boolean checkAvailability(String mentorId, LocalDateTime requestedStart, int durationHours) {

        LocalDateTime requestedEnd = requestedStart.plusHours(durationHours);


        for (AvailabilitySlot slot : MENTOR_SCHEDULE) {
            if(slot.mentorId.equals(mentorId)) {
                boolean startsOnTime = requestedStart.isAfter(slot.startTime) || requestedStart.equals(slot.startTime);
                boolean endsOnTime = requestedEnd.isBefore(slot.endTime) || requestedEnd.equals(slot.endTime);

                if(startsOnTime && endsOnTime) {
                    return true;
                }
            }
        }
        return false;
    }
}
