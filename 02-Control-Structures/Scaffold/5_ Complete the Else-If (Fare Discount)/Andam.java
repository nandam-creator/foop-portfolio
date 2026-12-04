import java.util.Scanner;

public class Andam {
    public static void main(String args[]){
        Scanner input = new Scanner(System.in);
        final double MINIMUM_FARE = 13.00;
        final double DISCOUNT = 0.20;
        char type = input.next().charAt(0);
        double fare;
        if (type == 'S') {
            System.out.println("Passenger: Student");
            fare = MINIMUM_FARE - (MINIMUM_FARE * DISCOUNT);
        } else if (type == 'C') {
            System.out.println("Passenger: Senior Citizen");
            fare = MINIMUM_FARE - (MINIMUM_FARE * DISCOUNT);
        } else if (type == 'P'){
            System.out.println("Passenger: PWD");
            fare = MINIMUM_FARE - (MINIMUM_FARE * DISCOUNT);
        } else {
            System.out.println("Passenger: Regular");
            fare = MINIMUM_FARE;
        }
        System.out.printf("Fare: P%.2f%n", fare);
        
    }
}