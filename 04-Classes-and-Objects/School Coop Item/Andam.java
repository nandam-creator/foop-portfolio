import java.util.Scanner;

public class Andam {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        String name1 = input.nextLine();
        double price1 = input.nextDouble();
        int stock1 = input.nextInt();
        double newPrice = input.nextDouble();
        
        CoopItem item = new CoopItem(name1,price1,stock1);
        item.showInfo();
        if (newPrice > 0) {
            System.out.printf("After price update:%n ");
            item.setPrice(newPrice);
            item.showInfo();
        } else {
            System.out.printf("After price update:%n ");
            item.showInfo();
        }
    }
}