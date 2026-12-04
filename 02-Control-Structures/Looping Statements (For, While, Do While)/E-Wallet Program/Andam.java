import java.util.Scanner;

public class Andam {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        double balance = input.nextDouble();
        int choice;
        do {
            choice = input.nextInt();
            switch(choice) {
                case 1:
                    double cashIn = input.nextDouble();
                    input.nextLine();
                    balance += cashIn;
                    System.out.printf("Cash In: P%.2f | Balance: P%.2f%n",cashIn,balance);
                    break;
                case 2:
                    double payment = input.nextDouble();
                    input.nextLine();
                    if (payment<= balance) {
                       balance -= payment;
                       System.out.printf("Payment: P%.2f | Balance P%.2f%n", payment, balance);
                    }  else {
                        System.out.printf("Payment declined. Not enough balance.%n");
                    }
                    break;
                case 3: 
                    System.out.printf("Balance: P%.2f%n", balance);
                    break;
                case 4:
                    System.out.printf("Thank You!%nFinal Balance: P%.2f%n", balance);
                    break;
                default:
                    System.out.printf("Invalid choice.");
                    break;
            }
        } while (choice !=4);
    }
}