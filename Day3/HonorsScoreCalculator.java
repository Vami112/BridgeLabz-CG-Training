// QUESTION 11:
// University Ending Score & Honors Standing Converter
// Scenario
// At Meridian Institute, ending standing combines 3 numeric subject marks (out of 100) into a percentage, converts percentage to a 10-point score (percentage / 10.0), and checks honors: >= 8.5 earns 'First Division with Distinction' (only if every single subject mark is >= 50), >= 6.0 earns 'First Division', >= 4.0 earns 'Pass', and below 4.0 (or any subject < 40) earns 'Fail'.
// Evaluate subject marks 92, 88, and 90 and display percentage, 10-point score, and ending standing.
// Subject Floor: Any subject strictly below 40 forces 'Fail' regardless of average.
// Honors Floor: Distinction requires 10-point score >= 8.5 AND every subject >= 50.
// Problem Requirement
// Convert 3 subject marks to percentage, 10-point score, and academic standing obeying subject floors.
// Sample Input
// Marks: 92, 88, 90
// Sample Output
// Percentage: 90.00% | Score: 9.00/10 | Standing: First Division with Distinction



import java.util.Scanner;

public class HonorsScoreCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter marks of Subject 1: ");
        int mark1 = sc.nextInt();
        System.out.print("Enter marks of Subject 2: ");
        int mark2 = sc.nextInt();
        System.out.print("Enter marks of Subject 3: ");
        int mark3 = sc.nextInt();

        int total = mark1 + mark2 + mark3;
        double percentage = (total / 300.0) * 100;
        double score = percentage / 10.0;
        String standing;

        if (mark1 < 40 || mark2 < 40 || mark3 < 40) {
            standing = "Fail";
        } else if (score >= 8.5 && mark1 >= 50 && mark2 >= 50 && mark3 >= 50) {
            standing = "First Division with Distinction";
        } else if (score >= 6.0) {
            standing = "First Division";
        } else if (score >= 4.0) {
            standing = "Pass";
        } else {
            standing = "Fail";
        }

        System.out.printf("Percentage: %.2f%%%n", percentage);
        System.out.printf("Score: %.2f/10%n", score);
        System.out.println("Standing: " + standing);
    }
}

