package com.stemlink.tutor.util;

public class FeeCalculator {
    // Constants
    private static final double STANDARD_RATE = 1500.0;
    private static final double URGENT_RATE = 2500.0;
    private static final double GROUP_RATE = 1200.0;
    private static final double PLATFORM_FEE_PERCENTAGE = 0.15;

    // Calculates base fee based on booking type
    public static double calculateBaseFee(String bookingType, int hours){
        if(bookingType.equals("STANDARD")){
            return STANDARD_RATE*hours;
        }
        if(bookingType.equals("URGENT")){
            return URGENT_RATE*hours;
        }
        if(bookingType.equals("GROUP")){
            return GROUP_RATE*hours;
        }
        return 0;
    }

    // Calculates platform fee (15% of base fee)
    public static double calculatePlatformFee(double baseFee){
        return baseFee*PLATFORM_FEE_PERCENTAGE;
    }

    // Calculates total (base + platform fee)
    public static double calculateTotal(String bookingType, int hours){
        double baseFee = calculateBaseFee(bookingType, hours);
        return baseFee + calculatePlatformFee(baseFee);
    }
}
