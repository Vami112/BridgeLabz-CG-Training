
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
