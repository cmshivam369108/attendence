
package com.example;

public class App {
    public static void main(String[] args) {
        int totalClasses = Integer.parseInt(args[0]);
        int attendedClasses = Integer.parseInt(args[1]);
        double attendancePercentage = ((double) attendedClasses / totalClasses) * 100;
        System.out.printf("Attendance Percentage: %.2f%%\n", attendancePercentage);
        if (attendancePercentage > 75) {
            System.out.println("Eligible to appear for exams.");
        } else {
            System.out.println("Not eligible to appear for exams.");
        }
    }
}
