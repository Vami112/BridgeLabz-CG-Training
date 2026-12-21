import java.util.Scanner;

public class EnergySelector {
    public static void main(String[] args){
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter Season [S(Summer)/W(Winter)]: ");
        char season = sc.next().toUpperCase().charAt(0);
        System.out.print("Temperature in Celsius: ");
        double temp = sc.nextDouble();
        if (season == 'S'){
            if (temp > 28){
                System.out.println("High Cool");
            } else if (temp >= 23){
                System.out.println("Eco Cool");
            } else {
                System.out.println("Fan Only");
            }
        } else if (season == 'W'){
            if (temp < 16){
                System.out.println("High Heat");
            } else if (temp <= 22){
                System.out.println("Eco Heat");
            } else {
                System.out.println("Fan Only");
            }
        } else {
            System.out.println("Invalid Season");
        }


    }
}
