// QUESTION 15:
// Parcel Delivery Priority Lane Score Assigner
// Scenario
// Before morning dispatch, supervisor Rakesh computes a simple numeric priority rating: fragile adds +40 points, perishable adds +50 points, express adds +30 points, and distance over 200 km adds +20 points. Ratings >= 80 label 'Tier-1 Urgent', 40-79 label 'Tier-2 Fast', and <40 label 'Tier-3 Standard'.
// Evaluate a fragile, express, 250 km parcel (non-perishable) and print its score and label.
// 1. Additive Points: Fragile (+40), Perishable (+50), Express (+30), Distance > 200 km (+20).
// 2. Tiers: >=80 Urgent, >=40 Fast, <40 Standard.
// Problem Requirement
// Sum conditional priority points for a shipment and assign its urgency tier.
// Sample Input
// Fragile: Yes | Perishable: No | Express: Yes | Distance: 250 km
// Sample Output
// Priority Score: 90 | Tier: Tier-1 Urgent




import java.util.Scanner;

public class ParcelPriority {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Fragile (true/false): ");
        boolean fragile = sc.nextBoolean();

        System.out.print("Perishable (true/false): ");
        boolean perishable = sc.nextBoolean();

        System.out.print("Express (true/false): ");
        boolean express = sc.nextBoolean();

        System.out.print("Enter distance: ");
        int distance = sc.nextInt();

        int score = 0;

        if (fragile) {
            score = score + 40;
        }

        if (perishable) {
            score = score + 50;
        }

        if (express) {
            score = score + 30;
        }

        if (distance > 200) {
            score = score + 20;
        }

        System.out.println("Priority Score: " + score);

        if (score >= 80) {
            System.out.println("Tier: Tier-1 Urgent");
        } else if (score >= 40) {
            System.out.println("Tier: Tier-2 Fast");
        } else {
            System.out.println("Tier: Tier-3 Standard");
        }
    }
}

