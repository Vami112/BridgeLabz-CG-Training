// QUESTION 13:
// Exact Change Coin & Note Minimum Breakdown
// Scenario
// At Central Metro Vending, customers insert large notes and expect exact change in the fewest Indian notes/coins from Rs 500, 200, 100, 50, 20, 10, 5, 2, and 1.
// Compute change owed when a passenger pays Rs 2000 for a Rs 637 ticket and display the count of each note and coin handed back.
// 1. Change Owed: Paid amount minus ticket fare.
// 2. Greedy Division: Divide and take remainder sequentially from Rs 500 down to Re 1.
// Problem Requirement
// Calculate exact change from Rs 2000 minus Rs 637 broken into standard Rupee denominations.
// Sample Input
// Paid: Rs 2000 | Ticket Fare: Rs 637
// Sample Output
// Change Owed: Rs 1363
// 500x2 | 200x1 | 100x1 | 50x1 | 10x1 | 2x1 | 1x1




import java.util.Scanner;

public class ChangeBreakdown {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter paid amount: ");
        int paid = sc.nextInt();

        System.out.print("Enter ticket fare: ");
        int fare = sc.nextInt();

        int change = paid - fare;

        System.out.println("Change Owed: Rs " + change);

        int count;

        count = change / 500;
        if (count > 0) {
            System.out.print("500x" + count + " | ");
        }
        change = change % 500;

        count = change / 200;
        if (count > 0) {
            System.out.print("200x" + count + " | ");
        }
        change = change % 200;

        count = change / 100;
        if (count > 0) {
            System.out.print("100x" + count + " | ");
        }
        change = change % 100;

        count = change / 50;
        if (count > 0) {
            System.out.print("50x" + count + " | ");
        }
        change = change % 50;

        count = change / 20;
        if (count > 0) {
            System.out.print("20x" + count + " | ");
        }
        change = change % 20;

        count = change / 10;
        if (count > 0) {
            System.out.print("10x" + count + " | ");
        }
        change = change % 10;

        count = change / 5;
        if (count > 0) {
            System.out.print("5x" + count + " | ");
        }
        change = change % 5;

        count = change / 2;
        if (count > 0) {
            System.out.print("2x" + count + " | ");
        }
        change = change % 2;

        count = change / 1;
        if (count > 0) {
            System.out.print("1x" + count);
        }
    }
}
