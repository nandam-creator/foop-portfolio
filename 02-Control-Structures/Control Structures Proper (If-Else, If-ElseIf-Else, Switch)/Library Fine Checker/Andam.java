import java.util.Scanner;

public class Andam {
    public static void main(String[]args){
        Scanner input = new Scanner(System.in);
        String name = input.nextLine();
        char type = input.next().charAt(0);
        int days = input.nextInt();
        double ratePerDay;
        String borrowing;
        if (type == 'R') {
            ratePerDay = 20.00;
        } else if (type == 'F') {
            ratePerDay = 10.00; 
        } else {
            ratePerDay = 5.00;
        }
        double fine = days * ratePerDay;
        
        if (fine >= 100.00) {
            borrowing = "Suspended";
        } else {
            borrowing = "Allowed";
        }
        System.out.printf("Borrower: %s%nDays Overdue: %d%nFine: P%.2f%nBorrowing: %s", name, days, fine, borrowing);
    }
    
}