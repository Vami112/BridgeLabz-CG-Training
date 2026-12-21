// QUESTION 10:
// Combined Access Rights Checker (View, Edit, Delete)
// Scenario
// At ArchiveVault, compact numeric permission masks encode three rights inside one single number: 1 = View, 2 = Edit, and 4 = Delete. For example, permission code 5 combines View (1) and Delete (4).
// Test permission code 5 against each right independently using paired number-flag checks and print Yes/No beside each right.
// 1. Flag Weights: View = 1, Edit = 2, Delete = 4.
// 2. Separate Checks: Report Yes or No for View, Edit, and Delete independently.
// Problem Requirement
// Decode numeric permission flags (1=View, 2=Edit, 4=Delete) using paired number-flag checks.
// Sample Input
// Permission Code: 5
// Sample Output
// Code 5 -> View: Yes | Edit: No | Delete: Yes


import java.util.Scanner;

public class AccessRightsChecker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Permission Code: ");
        int code = sc.nextInt();
        if ((code & 1) != 0) {
            System.out.print("View: Yes | ");
        } else {
            System.out.print("View: No | ");
        }

        if ((code & 2) != 0) {
            System.out.print("Edit: Yes | ");
        } else {
            System.out.print("Edit: No | ");
        }

        if ((code & 4) != 0) {
            System.out.println("Delete: Yes");
        } else {
            System.out.println("Delete: No");
        }
    }
}

