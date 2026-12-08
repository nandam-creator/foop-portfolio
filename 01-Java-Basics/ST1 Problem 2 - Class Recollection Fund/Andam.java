import java.util.Scanner;

public class Andam {
    public static void main(String [] args) {
        Scanner input = new Scanner (System.in);
        final double FEE = 350.0;
        int studentNumber = input.nextInt();
        
        String status = "";
        int fullPaid = 0;
        int partialPaid = 0;
        int unpaid = 0;
        double totalCollected = 0.0;
        int i = 0;
        
        for (i = 1; i<= studentNumber ; i++){
            double amount = input.nextDouble();
            if (amount < 0 ) {
                System.out.println("Student " + i + ": Invalid amount");
                continue;
            }
            
            if (amount >= FEE) {
                status = "Fully Paid";
                fullPaid++;
            } else if (amount < FEE && amount > 0 ) {
                status = "Partial";
                partialPaid++;
            } else {
                status = "Unpaid";
                unpaid++;
            }
            totalCollected += amount;
            System.out.printf("Student %d: P%.2f %s%n", i, amount, status);
        }
        double remaining = studentNumber * FEE - totalCollected;
        System.out.printf("Fully Paid: %d%nPartial: %d%nUnpaid: %d%nTotal Collected: P%.2f%nRemaining Balance: P%.2f%n", fullPaid, partialPaid, unpaid, totalCollected, remaining);
    }
}