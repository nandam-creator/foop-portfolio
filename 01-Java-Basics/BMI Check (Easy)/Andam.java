import java.util.Scanner;

public class Andam {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        final double NBMI = 18.5;
        final double OBMI = 25.0;
        
        String name = input.nextLine();
        double weight = input.nextDouble();
        double cmheight = input.nextDouble();
        double mheight = cmheight / 100.0;
        double bmi = (weight / (mheight*mheight));
        boolean nbmi = bmi>= NBMI && bmi < OBMI;
        
        System.out.printf("Name: %s%nWeight: %.2f kg", name, weight);
        System.out.printf("%nHeight: %.2f m", mheight);
        System.out.printf("%nBMI: %.2f", bmi);
        System.out.printf("%nNormal BMI: %b", nbmi);
        
        
        
    }
}