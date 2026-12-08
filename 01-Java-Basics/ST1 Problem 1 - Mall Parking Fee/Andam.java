import java.util.Scanner;

public class Andam {
    public static void main(String[]args) {
        Scanner input = new Scanner(System.in);
        String plate = input.nextLine();
        char type = input.next().charAt(0);
        int hours = input.nextInt();
        
        String vehicle = "";
        double firstRate= 0.0;
        double extraRate = 0.0;
        
        switch (type) {
            
            case 'C': 
                vehicle = "Car";
                firstRate = 50.0;
                extraRate = 20.0;
                break;
            case 'M':
                vehicle = "Motorcycle";
                firstRate = 30.0;
                extraRate = 10.0;
                break;
            default:
                vehicle = "Invalid";
                System.out.print("Invalid vehicle type.");
                break;
        }
        double parkingFee = firstRate;
        if (hours > 3) {
            parkingFee += (hours - 3 ) * extraRate;
        } else {
            parkingFee += 0.0;
        }
        
        double overnightFee;
        if (hours > 12) {
            overnightFee = 150.0;
        } else {
            overnightFee = 0.0;
        }
        double totalFee = parkingFee + overnightFee;
        if (vehicle != "Invalid"){
        System.out.printf("Plate Number: %s%nVehicle: %s%nHours Parked: %d%nParking Fee: P%.2f%nOvernight Fee: P%.2f%nTotal: P%.2f", plate, vehicle,hours, parkingFee,overnightFee, totalFee);
        } else {
            System.out.print("Invalid vehicle type.");
        }
    }
}