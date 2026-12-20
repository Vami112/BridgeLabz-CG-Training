// QUESTION 3:
// Calendar Next-Day Date Rollover Calculator
// Scenario
// Before sending scheduled reminder letters at Meridian Bank, clerk Vikram checks what tomorrow's exact calendar date will be from any given day, 
// month, and year—correctly rolling over 30-day months, 31-day months, leap-year February (29 days vs 28 days), and December 31 into January 1 of the next year.
// Compute tomorrow's exact date starting from 28-02-2024 and verify it rolls smoothly to 29-02-2024.
// Month Length Rule: Handle 31-day months, 30-day months, and leap-aware February.Year Rollover: December 31 moves to 01-01 of (year + 1).
// Problem Requirement
// Calculate the exact next calendar date accounting for month lengths, leap years, and year rollover.
// Sample Input
// Current Date: 28-02-2024
// Sample Output
// Next Date: 29-02-2024




import java.util.Scanner;

public class NextDateCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Day: ");
        int day = sc.nextInt();

        System.out.print("Enter Month: ");
        int month = sc.nextInt();

        System.out.print("Enter Year: ");
        int year = sc.nextInt();

        int days = 31;

        if (month == 4 || month == 6 || month == 9 || month == 11) {
            days = 30;
        } else if (month == 2) {
            if ((year % 400 == 0) || (year % 4 == 0 && year % 100 != 0)) {
                days = 29;
            } else {
                days = 28;
            }
        }

        if (day < days) {
            day++;
        } else {
            day = 1;

            if (month == 12) {
                month = 1;
                year++;
            } else {
                month++;
            }
        }

        System.out.printf("Next Date: %02d-%02d-%d%n", day, month, year);
    }
}
