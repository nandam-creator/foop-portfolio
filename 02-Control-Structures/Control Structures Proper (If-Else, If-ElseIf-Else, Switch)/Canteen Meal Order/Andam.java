import java.util.Scanner;

public class Andam {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        int mealNumber = input.nextInt();
        int quantity = input.nextInt();
        String meal;
        double price;
        
        switch(mealNumber){
            case 1:
                meal = "Chicken Adobo with Rice";
                price = 65.00;
                break;
            case 2: 
                meal = "Pork Sinigang with Rice";
                price = 75.00;
                break;
            case 3:
                meal = "Pancit Canton";
                price = 45.00;
                break;
            case 4:
                meal = "Tortang Talong with Rice";
                price = 55.00;
                break;
            default:
                meal = "None";
                price = 0;
        }
        double total = price * quantity;
        if (mealNumber >= 1 && mealNumber <= 4){
        System.out.printf("Meal: %s%nPrice: P%.2f%nQuantity: %d%nTotal: P%.2f", meal,price,quantity,total);
        } else {
            System.out.printf("Invalid meal number");
        }
    }
}