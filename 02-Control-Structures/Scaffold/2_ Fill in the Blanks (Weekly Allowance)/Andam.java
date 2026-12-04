import java.util.Scanner;

public class Andam {
    public static void main(String [] args){
        final int SCHOOL_DAYS = 5;
        Scanner input = new Scanner(System.in);
        String name = input.nextLine();
        double weekly = input.nextDouble();
        double daily = weekly / SCHOOL_DAYS;
        System.out.printf("Name: %s%nWeekly Allowance: P%.2f%nDaily Allowance: P%.2f",name,weekly,daily);
        
    }
}