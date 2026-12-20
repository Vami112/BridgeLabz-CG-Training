// QUESTION 8:
// Warehouse Four-Corner Overlap Rectangle Checker
// Scenario
// At MegaBay Storage, floor planner Sanjay verifies whether two reserved rectangular floor zones overlap on the ground map. Zone 1 spans bottom-left (0,0) to top-right (5,5), while Zone 2 spans (3,3) to (8,8). Two rectangles fail to overlap only when one sits completely left, right, above, or below the other.
// Check both zones and also report the overlapping area in square meters if they collide.
// 1. Overlap Area: Compute overlap width = min(x2, x4) - max(x1, x3) and height = min(y2, y4) - max(y1, y3).
// 2. Verdict: Overlap exists when width > 0 AND height > 0.
// Problem Requirement
// Detect whether two axis-aligned rectangles overlap and compute the overlap area.
// Sample Input
// Zone 1: (0,0) to (5,5) | Zone 2: (3,3) to (8,8)
// Sample Output
// Zones Overlap: Yes | Overlap Area: 4 sq.m




import java.util.Scanner;

public class RectangleOverlap {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Zone 1 coordinates:");
        double x1 = sc.nextDouble();
        double y1 = sc.nextDouble();
        double x2 = sc.nextDouble();
        double y2 = sc.nextDouble();

        System.out.println("Enter Zone 2 coordinates:");
        double x3 = sc.nextDouble();
        double y3 = sc.nextDouble();
        double x4 = sc.nextDouble();
        double y4 = sc.nextDouble();

        double width = Math.min(x2, x4) - Math.max(x1, x3);
        double height = Math.min(y2, y4) - Math.max(y1, y3);

        if (width > 0 && height > 0) {
            double area = width * height;

            System.out.printf("Zones Overlap: Yes | Overlap Area: %.0f sq.m%n", area);
        } else {
            System.out.println("Zones Overlap: No | Overlap Area: 0 sq.m");
        }
    }
}
