import java.util.Scanner;

public class Andam {
    public static void main(String [] args) {
        Scanner input = new Scanner(System.in);
        final double boatFare = 30.00;
        final double beachentrance = 150.00;
        final double cottage = 1500.00;
        final int minutesinHour = 60;
        
        System.out.print("Enter Group Leader Name: ");
        String leadername = input.nextLine();
        System.out.print("Enter Amount of People: ");
        int peopleamount = input.nextInt();
        System.out.print("Enter Total Travel Time in Minutes: ");
        int totaltravelTime = input.nextInt();
        System.out.print("Enter Budget Per Person: ");
        double budget = input.nextDouble();
        double totalboatFare = (peopleamount * boatFare) * 2;
        double totalbeachEntrance = peopleamount * beachentrance;
        double totalAmount = totalboatFare + totalbeachEntrance + cottage; 
        double perPerson = totalAmount / peopleamount;
        int travelTimeH = totaltravelTime / minutesinHour;
        int travelTimeM = totaltravelTime % minutesinHour;
        boolean withinBudget = budget >= perPerson;
        
        System.out.printf("%nDay Trip to \"Island Garden City of Samal\"%nLeader:%s%nGroup Size: %d%n", leadername, peopleamount);
        System.out.printf("%-14s%12s%n", "Item", "Amount (P)");
        System.out.printf("%-14s%12.2f%n", "Boat Fare", totalboatFare);
        System.out.printf("%-14s%12.2f%n", "Entrance Fee", totalbeachEntrance);
        System.out.printf("%-14s%12.2f%n", "Cottage", cottage);
        System.out.printf("%-14s%12.2f%n", "Total", totalAmount);
        System.out.printf("%-14s%12.2f%n", "Per Person", perPerson);
        System.out.printf("Travel time: %d hr %d min%n",travelTimeH, travelTimeM);
        System.out.printf("Within Budget: %b", withinBudget);
        
    }
    
}