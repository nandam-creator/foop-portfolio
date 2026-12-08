import java.util.Scanner;

public class Andam {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        final double REFILL_COST = 25.00;
        final double LITER_PC = 18.9;
        final int CPT = 6;
        
        System.out.print("Enter Containers Ordered: ");
        int containers = input.nextInt();
        input.nextLine();
        System.out.print("Enter Name: ");
        String name = input.nextLine();
        System.out.print("Enter Cash Given: ");
        double cash = input.nextDouble();
        double liters = containers * LITER_PC;
        int litersint = (int) liters;
        int ftt = containers / CPT;
        int extraContainers = containers % CPT;
        double totalCost = containers * REFILL_COST;
        double change = cash - totalCost;
        boolean paidExact = cash == totalCost;
        
      
      
        System.out.printf("Customer: %s%nContainers: %d%n", name, containers);
        System.out.printf("Water Delivered: %d liters%n", litersint);
        System.out.printf("Full Trips: %d%n", ftt);
        System.out.printf("Extra Containers: %d%n", extraContainers);
        System.out.printf("Total Cost: P%.2f%n", totalCost);
        System.out.printf("Cash: P%.2f%n", cash);
        System.out.printf("Change: P%.2f%n", change);
        System.out.printf("Exact Payment: %b", paidExact);
        
    }
}