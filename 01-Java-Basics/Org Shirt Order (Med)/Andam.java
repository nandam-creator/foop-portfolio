import java.util.Scanner;
public class Andam {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        final double price = 285.00;
        final int shirtsperpack = 5;
        
        System.out.print("Enter Shirt Amount: ");
        int shirts = input.nextInt();
        input.nextLine();
        System.out.print("Enter Full Name: ");
        String name = input.nextLine();
        System.out.print("Enter Size: ");
        String size = input.nextLine();
        char charsize = size.charAt(0);
        System.out.print("Enter Paid So Far: ");
        double paidsofar = input.nextDouble();
        int fullpack = shirts / shirtsperpack;
        int looseShirt = shirts % shirtsperpack;
        double totalCost = shirts * price;
        double balancetopay= totalCost - paidsofar;
        double percent = ((paidsofar/totalCost)* 100 );
        int percentint = (int) percent;
        boolean fullyPaid = paidsofar >= totalCost;
        
        System.out.printf("Buyer: %s%nSize: %c%nShirts: %d%n", name, charsize, shirts);
        System.out.printf("Packs of 5: %d%n", fullpack);
        System.out.printf("Loose Shirts: %d%n", looseShirt);
        System.out.printf("Total Cost: P%.2f%n", totalCost);
        System.out.printf("Amount Paid: P%.2f%n", paidsofar);
        System.out.printf("Balance: P%.2f%n", balancetopay);
        System.out.printf("Percent Paid: %d%%",percentint);
        System.out.printf("%nFully Paid: %b", fullyPaid);
        
    }
}