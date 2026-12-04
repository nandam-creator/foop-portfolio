import java.util.Scanner;

public class Andam {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        final double price = 15.00;
        int days = input.nextInt();
        int totalSold = 0;
        int soldOutDay = 0;
    
        for (int day = 1; day<= days; day++) {
        int turon = input.nextInt();
        System.out.println("Day: " + day + ": " + turon + " pieces");
        totalSold += turon;
        if (turon >= 120) {
            soldOutDay++;
            }
        }
        double totalSales = totalSold * price;
        double average = (double) totalSold / days;
    
        System.out.printf("Total Pieces: %d%nTotal Sales: P%.2f%nAverage per Day: %.2f%nSold-Out Days: %d", totalSold, totalSales, average, soldOutDay);
    } 
}