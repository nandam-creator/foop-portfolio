// Disclosure: We Looked up online (not covered in lesson):
// - input validation loop using hasNextInt()/hasNextDouble() with input.next()
// - Character.toUpperCase() for case-insensitive size input
// - String.equalsIgnoreCase() for Yes/No input
// We wrote the rest of the program with my other 2 members.
// ===================== SAMPLE RUNS =====================
//
// Sample Run 1 - View prices, then exit
// --- Input (one entry per line, in order) ---
// 1
// 5
// --- Output ---
//
// Welcome Staff Member!
// (1)View Service Price, Quantity inputed, and Price per piece.
// (2)Input Quantity Ordered.
// (3)Input Size(S,A,L) And Specify if Colored or not (Yes/No).
// (4)Calculate Total Price and Change of Customer.
// (5)Exit Program.
// Please Enter Your Choice:
//
// Service Prices:
// Short: 2.00 | Colored: 4.00
// A4: 4.00 | Colored: 6.00
// Long: 6.00 | Colored: 8.00
// Colored Fee: 2.00
// Quantity: 0 pcs | Price per piece: 0.00
//
// Welcome Staff Member!
// (1)View Service Price, Quantity inputed, and Price per piece.
// (2)Input Quantity Ordered.
// (3)Input Size(S,A,L) And Specify if Colored or not (Yes/No).
// (4)Calculate Total Price and Change of Customer.
// (5)Exit Program.
// Please Enter Your Choice:
//
// Thank you for using A.N.G printing system!
//
// Sample Run 2 - Normal order: 10 pcs, Long, Colored, cash 100
// --- Input (one entry per line, in order) ---
// 2
// 10
// 3
// L
// Yes
// 4
// 100
// 5
// --- Output ---
//
// Welcome Staff Member!
// (1)View Service Price, Quantity inputed, and Price per piece.
// (2)Input Quantity Ordered.
// (3)Input Size(S,A,L) And Specify if Colored or not (Yes/No).
// (4)Calculate Total Price and Change of Customer.
// (5)Exit Program.
// Please Enter Your Choice:
//
// Input Quantity Ordered by Customer: Quantity: 10 pcs.
//
// Welcome Staff Member!
// (1)View Service Price, Quantity inputed, and Price per piece.
// (2)Input Quantity Ordered.
// (3)Input Size(S,A,L) And Specify if Colored or not (Yes/No).
// (4)Calculate Total Price and Change of Customer.
// (5)Exit Program.
// Please Enter Your Choice:
// 
// Input Size of Customer(S/A/L): 
// Input if Colored or not (Yes/No): 
// Price per piece: 8.00 | Colored: Yes
//
// Welcome Staff Member!
// (1)View Service Price, Quantity inputed, and Price per piece.
// (2)Input Quantity Ordered.
// (3)Input Size(S,A,L) And Specify if Colored or not (Yes/No).
// (4)Calculate Total Price and Change of Customer.
// (5)Exit Program.
// Please Enter Your Choice:
// 
// Total Amount to Pay: 80.00
// Please Input Customer Cash: 
// Change: 20.00
//
// Welcome Staff Member!
// (1)View Service Price, Quantity inputed, and Price per piece.
// (2)Input Quantity Ordered.
// (3)Input Size(S,A,L) And Specify if Colored or not (Yes/No).
// (4)Calculate Total Price and Change of Customer.
// (5)Exit Program.
// Please Enter Your Choice:
// 
// Thank you for using A.N.G printing system!
//
// Sample Run 3 - Wrong inputs handled (bad menu choice, bad quantity, price not set, bad size, bad Yes/No, insufficient cash)
// --- Input (one entry per line, in order) ---
// abc
// 9
// 2
// xyz
// 5
// 4
// 3
// q
// S
// maybe
// s
// no
// 4
// 5
// 5
// --- Output ---
//
// Welcome Staff Member!
// (1)View Service Price, Quantity inputed, and Price per piece.
// (2)Input Quantity Ordered.
// (3)Input Size(S,A,L) And Specify if Colored or not (Yes/No).
// (4)Calculate Total Price and Change of Customer.
// (5)Exit Program.
// Please Enter Your Choice: 
// Invalid input. Enter a valid menu choice: 
// Invalid Choice, Please input a valid choice.
//
// Welcome Staff Member!
// (1)View Service Price, Quantity inputed, and Price per piece.
// (2)Input Quantity Ordered.
// (3)Input Size(S,A,L) And Specify if Colored or not (Yes/No).
// (4)Calculate Total Price and Change of Customer.
// (5)Exit Program.
// Please Enter Your Choice:
// 
// Input Quantity Ordered by Customer: 
// Invalid quantity. Please enter a whole number: 
// Quantity: 5 pcs.
//
// Welcome Staff Member!
// (1)View Service Price, Quantity inputed, and Price per piece.
// (2)Input Quantity Ordered.
// (3)Input Size(S,A,L) And Specify if Colored or not (Yes/No).
// (4)Calculate Total Price and Change of Customer.
// (5)Exit Program.
// Please Enter Your Choice:
// 
// Invalid price please enter a number greater than 0.(Menu 3)
//
// Welcome Staff Member!
// (1)View Service Price, Quantity inputed, and Price per piece.
// (2)Input Quantity Ordered.
// (3)Input Size(S,A,L) And Specify if Colored or not (Yes/No).
// (4)Calculate Total Price and Change of Customer.
// (5)Exit Program.
// Please Enter Your Choice:
// 
// Input Size of Customer(S/A/L):
// Invalid Size Typed.
//
// Input Size of Customer(S/A/L):
// Input if Colored or not (Yes/No):
// Invalid Response, Please try again.
//
// Input Size of Customer(S/A/L):
// Input if Colored or not (Yes/No):
// Price per piece: 2.00 | Colored: no
//
// Welcome Staff Member!
// (1)View Service Price, Quantity inputed, and Price per piece.
// (2)Input Quantity Ordered.
// (3)Input Size(S,A,L) And Specify if Colored or not (Yes/No).
// (4)Calculate Total Price and Change of Customer.
// (5)Exit Program.
// Please Enter Your Choice:
// 
// Total Amount to Pay: 10.00
// Please Input Customer Cash: 
// Insufficient Cash Amount
//
// Welcome Staff Member!
// (1)View Service Price, Quantity inputed, and Price per piece.
// (2)Input Quantity Ordered.
// (3)Input Size(S,A,L) And Specify if Colored or not (Yes/No).
// (4)Calculate Total Price and Change of Customer.
// (5)Exit Program.
// Please Enter Your Choice:
// 
// Thank you for using A.N.G printing system!
// =======================================================

import java.util.Scanner;

public class PT1_FINAL_ANDAM_GENEBRALDO_NOVERA {

    public static void member(){
        System.out.printf("%nWelcome Staff Member!%n(1)View Service Price, Quantity inputed, and Price per piece.%n(2)Input Quantity Ordered.%n(3)Input Size(S,A,L) And Specify if Colored or not (Yes/No).%n(4)Calculate Total Price and Change of Customer.%n(5)Exit Program.%nPlease Enter Your Choice: ");
    
    }

    public static double calc(int quantity,double price){
        return quantity * price;
    }
    public static double calcChange(double cash, double totalPrice){
        return cash - totalPrice;
    }
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        final double SHORT = 2.0;
        final double A4 = 4.0;
        final double LONG = 6.0;
        final double COLORED = 2.0;
        double coloredShort = SHORT + COLORED;
        double coloredA4 = A4 + COLORED;
        double coloredLong = LONG + COLORED;
        String color = " ";
        int choice;
        char size;
        double cash = 0.0;
        double change = 0.0;
        double price = 0.0;
        double totalPrice = 0.0;
        int quantity = 0;
        
        do{
            member();
            while (!input.hasNextInt()) {   // The code to check if the input is invalid guided from internet.
                System.out.printf("Invalid input. Enter a valid menu choice: "); 
                input.next();
            }
            choice = input.nextInt();
            input.nextLine();
            switch (choice) {
                case 1:
                    System.out.printf("%nService Prices:%n");
                    System.out.printf("Short: %.2f | Colored: %.2f%n", SHORT, coloredShort );
                    System.out.printf("A4: %.2f | Colored: %.2f%n", A4, coloredA4 );
                    System.out.printf("Long: %.2f | Colored: %.2f%n", LONG, coloredLong );
                    System.out.printf("Colored Fee: %.2f%n", COLORED);
                    System.out.printf("Quantity: %d pcs | Price per piece: %.2f%n", quantity, price);
                    break;
                case 2:
                    System.out.printf("%nInput Quantity Ordered by Customer: ");
                    while (!input.hasNextInt()) { // The code to check if the input is invalid guided from internet.
                        System.out.printf("Invalid quantity. Please enter a whole number: ");
                        input.next();
                    }
                    quantity = input.nextInt();
                    input.nextLine();
                    System.out.printf("Quantity: %d pcs.%n", quantity);
                    break;
                case 3:
                    do {
                        price = 0.0;
                        System.out.printf("%nInput Size of Customer(S/A/L): ");
                        size = Character.toUpperCase(input.next().charAt(0)); //toUpperCase for no case sensitivty command guided from internet
                        input.nextLine();
                        switch (size) {
                            case 'S':
                                System.out.printf("Input if Colored or not (Yes/No): ");
                                color = input.nextLine();
                                if (color.equalsIgnoreCase ("Yes")) {     //.equalsIgnoreCase command guided from internet
                                    price = coloredShort;
                                } else if (color.equalsIgnoreCase("No")) { //.equalsIgnoreCase guided from internet
                                    price = SHORT;
                                } else {
                                    System.out.printf("Invalid Response, Please try again.%n");
                                }
                                break;
                            case 'A':
                                System.out.printf("Input if Colored or not (Yes/No): ");
                                    color = input.nextLine();
                                if (color.equalsIgnoreCase ("Yes")) {     //.equalsIgnoreCase guided from internet
                                    price = coloredA4;
                                } else if (color.equalsIgnoreCase("No")) { //.equalsIgnoreCase guided from internet
                                    price = A4;
                                } else {
                                    System.out.printf("Invalid Response, Please try again.%n");
                                }
                                break;
                            case 'L':
                                System.out.printf("Input if Colored or not (Yes/No): ");
                                color = input.nextLine();
                                if (color.equalsIgnoreCase ("Yes")) {     //.equalsIgnoreCase guided from internet
                                    price = coloredLong;
                                } else if (color.equalsIgnoreCase("No")) { //.equalsIgnoreCase guided from internet
                                    price = LONG;
                                } else {
                                    System.out.printf("Invalid Response, Please try again.%n");
                                }
                                break;
                            default:
                                System.out.printf("Invalid Size Typed.%n");
                                break;
                        }
                    } while (price <= 0);
                    System.out.printf("Price per piece: %.2f | Colored: %s%n", price,color);
                    break;

                case 4:
                    if (quantity <= 0) {
                        System.out.printf("%nInvalid quantity please enter a number greater than 0.(Menu 2)%n");
                    } else if (price <= 0) {
                        System.out.printf("%nInvalid price please enter a number greater than 0.(Menu 3)%n");
                    } else {
                        totalPrice = calc(quantity, price);
                        System.out.printf("%nTotal Amount to Pay: %.2f%n", totalPrice);
                        System.out.printf("Please Input Customer Cash: ");
                        while (!input.hasNextDouble()) { // The code to check if the input is invalid guided from internet.
                            System.out.printf("Invalid cash. Please enter a valid number: ");
                            input.next();
                        }
                        cash = input.nextDouble();
                        input.nextLine();
                        if (cash < totalPrice) {
                            System.out.printf("%nInsufficient Cash Amount%n");
                        } else {
                            change = calcChange(cash, totalPrice);
                            System.out.printf("%nChange: %.2f%n", change);  
                        }
                    }
                    break;
                case 5:
                    System.out.printf("%nThank you for using A.N.G printing system!%n");
                    break;
                default:
                    System.out.printf("%nInvalid Choice, Please input a valid choice.%n");
                    break;
            }

        } while (choice != 5);

    }
}