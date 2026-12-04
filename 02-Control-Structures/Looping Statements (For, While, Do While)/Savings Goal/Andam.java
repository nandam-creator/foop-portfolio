import java.util.Scanner;

public class Andam {
    public static void main(String []args){
        Scanner input = new Scanner(System.in);
        String item = input.nextLine();
        double price = input.nextDouble();
        double amount = input.nextDouble();
        int totalWeeks = 0;
        double currentAmount = 0;
        
        while (currentAmount < price) {
            totalWeeks++;
            currentAmount += amount;
            System.out.printf("Week %d: P%.2f%n", totalWeeks, currentAmount);
            
        }
        double extraMoney = currentAmount - price;
        
        System.out.printf("Item: %s%nWeeks Needed: %d%nExtra Money P%.2f", item, totalWeeks, extraMoney);
        
    }
}