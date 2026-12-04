import java.util.Scanner;

public class Andam {
    public static void main(String[]args) {
        final int goal = 10000;
        Scanner input= new Scanner(System.in);
        int days = input.nextInt();
        
        int total = 0;
        int goalDays = 0;
        
        for (int day = 1; day<= days; day++) {
            int steps = input.nextInt();
            System.out.println("Day " + day + ": " + steps + " steps");
            total += steps;
            if (steps >= goal) {
                goalDays++;
            }
        }
        double average = (double) total / days;
        System.out.printf("Total Steps: %d%nAverage Steps: %.2f%nDays Goal Reached: %d", total, average, goalDays);
    }
}