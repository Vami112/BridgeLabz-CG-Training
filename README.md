# BridgeLabz-CG-Training

## Day 1

### 1. Income Tax Calculator

```java
import java.util.Scanner;

public class Question1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double income = sc.nextDouble();
        double tax = 0;

        if (income > 300000) {
            tax += (Math.min(income, 700000) - 300000) * 0.05;
        }
        if (income > 700000) {
            tax += (Math.min(income, 1200000) - 700000) * 0.10;
        }
        if (income > 1200000) {
            tax += (income - 1200000) * 0.15;
        }

        double cess = tax * 0.04;
        double total = tax + cess;

        System.out.printf("Base Tax: Rs %.2f%n", tax);
        System.out.printf("Cess: Rs %.2f%n", cess);
        System.out.printf("Total Tax: Rs %.2f%n", total);
        System.out.printf("Net Take-Home: Rs %.2f%n", income - total);
    }
}
```

### 2. Freight Cargo Calculator

```java
import java.util.Scanner;

public class Question2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        char zone = sc.next().charAt(0);
        double weight = sc.nextDouble();
        boolean hazardous = sc.nextBoolean();
        boolean priority = sc.nextBoolean();

        double rate = 0;

        switch (zone) {
            case 'N': rate = 12; break;
            case 'S': rate = 15; break;
            case 'E': rate = 18; break;
            case 'W': rate = 14; break;
        }

        double base = weight * rate;
        double heavy = weight > 50 ? base * 0.10 : 0;
        double hazard = hazardous ? 500 : 0;

        double total = base + heavy + hazard;

        if (priority) {
            total = total * 1.25;
        }

        System.out.printf("Zone Base Charge: Rs %.2f%n", base);
        System.out.printf("Heavy Fee: Rs %.2f%n", heavy);
        System.out.printf("Hazard Fee: Rs %.2f%n", hazard);
        System.out.printf("Priority Total: Rs %.2f%n", total);
    }
}
```

### 3. Next Date Calculator

```java
import java.util.Scanner;

public class Question3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int day = sc.nextInt();
        int month = sc.nextInt();
        int year = sc.nextInt();

        int[] days = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};

        if (year % 400 == 0 || (year % 4 == 0 && year % 100 != 0)) {
            days[1] = 29;
        }

        day++;

        if (day > days[month - 1]) {
            day = 1;
            month++;
        }

        if (month > 12) {
            month = 1;
            year++;
        }

        System.out.printf("Next Date: %02d-%02d-%04d", day, month, year);
    }
}
```

### 4. Clock Angle Calculator

```java
import java.util.Scanner;

public class Question4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int hour = sc.nextInt();
        int minute = sc.nextInt();

        double h = (hour % 12) * 30 + minute * 0.5;
        double m = minute * 6;

        double diff = Math.abs(h - m);
        double angle = Math.min(diff, 360 - diff);

        System.out.printf("Smaller Hand Angle at %d:%02d -> %.1f degrees",
                hour, minute, angle);
    }
}
```

## Day 2

### 5. Three-Factor Loan Approval Risk Tier Screener
[View Solution](Day2/LoanApproval.java)

### 6. Quadratic Equation Roots Nature and Value Finder
[View Solution](Day2/QuadraticRoots.java)

### 7. Hotel Room Tariff With Season, Weekend & Breakfast Rules
[View Solution](Day2/HotelBillCalculator.java)

### 8. Warehouse Four-Corner Overlap Rectangle Checker
[View Solution](Day2/RectangleOverlap.java)
