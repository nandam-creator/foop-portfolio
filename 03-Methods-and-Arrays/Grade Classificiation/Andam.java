import java.util.Scanner;

public class Andam {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int numberOfGrades = input.nextInt();
        int[] grade = new int[numberOfGrades];
        int passed = 0;
        int failed = 0;
        
        for (int i = 0; i < numberOfGrades; i++){
            grade[i] = input.nextInt();
            
            if (grade[i] >= 75) {
                passed++;
            } else {
                failed++;
            }
        }
        System.out.printf("Results:%nPass: %d%nFail: %d",passed, failed);
    }
}