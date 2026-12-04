import java.util.Scanner;

public class Andam {
    public static void main(String [] args){
        Scanner input = new Scanner(System.in);
        String name = input.nextLine();
        int sets = input.nextInt();
        int reps = input.nextInt();
        int totalReps = 0;
        
        System.out.printf("Exercise: %s%n", name);
        for (int set = 1; set <= sets; set ++){
            System.out.print("Set " + set + ":");
            for (int rep = 1; rep <= reps; rep++){
                System.out.print(rep + " ");
                totalReps++;
            }
            System.out.println();
            
        }
        System.out.printf("Total Reps: %d", totalReps);
    }
}