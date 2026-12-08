import java.util.Scanner;

public class Andam {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        final double DISCOUNT = 0.2;
        double baseFair = 13.0;
        double extraFair = 0.0;
        double fair = 0.0;
        double totalFair= 0.0;
        double discountAmount = 0.0;
        int totalPassengers = input.nextInt();
        
        for (int passenger = 1; passenger <= totalPassengers; passenger++){
            char passengerType = input.next().charAt(0);
            double km = input.nextDouble();
            switch (passengerType) {
                case 'S':
                    if (km > 4) {
                        extraFair = 1.80 * (km - 4);
                    } else {
                        extraFair = 0.0;
                    }
                    discountAmount = (baseFair + extraFair) * DISCOUNT;
                    fair = (baseFair + extraFair) - discountAmount;
                    totalFair += fair;
                    System.out.printf("Passenger %d: Student, %.1f km, P%.2f%n", passenger,km,fair);
                    break;
                case 'C':
                    if (km > 4) {
                        extraFair = 1.80 * (km - 4);
                    } else {
                        extraFair = 0.0;
                    }
                    discountAmount = (baseFair + extraFair) * DISCOUNT;
                    fair = (baseFair + extraFair) - discountAmount;
                    totalFair += fair;
                    System.out.printf("Passenger %d: Senior Citizen, %.1f km, P%.2f%n", passenger,km,fair);
                    break;
                case 'P':
                    if (km > 4) {
                        extraFair = 1.80 * (km - 4);
                    } else {
                        extraFair = 0.0;
                    }
                    discountAmount = (baseFair + extraFair) * DISCOUNT;
                    fair = (baseFair + extraFair) - discountAmount;
                    totalFair += fair;
                    System.out.printf("Passenger %d: PWD, %.1f km, P%.2f%n", passenger,km,fair);
                    break;
                default:
                    if (km > 4) {
                        extraFair = 1.80 * (km - 4);
                    } else {
                        extraFair = 0.0;
                    }
                    fair = baseFair + extraFair;
                    totalFair += fair;
                    System.out.printf("Passenger %d: Regular, %.1f km, P%.2f%n", passenger,km,fair);
                    break;
            }
        }
        System.out.printf("Total Fare: P%.2f", totalFair);
        
    }
}