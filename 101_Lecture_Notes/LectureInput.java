/*
    Lecture note example - Input!!
*/
import java.util.Scanner;
class LectureInput{
    public static void main(String args[]) {
        // Your Code Goes here!
        Scanner sc = new Scanner(System.in);
        double priceCup = 7.55;
        double priceIce = 5.32;
        double priceCook = 2.93;
        
        System.out.println("🍬Welcome to Sweets Cafe!🍬");
        System.out.println("Here is our menu:");
        System.out.println("1. 🧁 Cupcake - $" + priceCup);
        System.out.println("2. 🍨 Ice Cream -$" + priceIce);
        System.out.println("3. 🍪 Cookie - $" + priceCook);
        
        System.out.println("What is the name for the order?");
        String name = sc.nextLine();
        
        System.out.println();
        System.out.println("How many cupcakes would you like?");
        int quant1 = sc.nextInt();
        System.out.println("How many ice cream bowls would you like?");
        int quant2 = sc.nextInt();
        System.out.println("How many cookies would you like?");
        int quant3 = sc.nextInt();
        
        double total1 = priceCup*quant1;
        double total2 = priceIce*quant2;
        double total3 =priceCook*quant3;
        double total = total1 + total2 + total3;
        
        System.out.println(" ");
        System.out.println("Your total currently is: " + total);
        System.out.println("what percent would you like to tip?");
        double tipPercent = sc.nextDouble();
        
        double tip = total * (tipPercent/100);
        double grandTotal = tip + total;
        
        System.out.println(" ");
        System.out.println("--------------------------");
        System.out.println(name +"'s Reciept:");
        System.out.println(quant1 + " x Cupcake = " + total1);
        System.out.println(quant2 + " x Ice Cream = " + total2);
        System.out.println(quant3 + " x Cookie = " + total3);
        System.out.println("Tip (" + tipPercent + "%) = " + tip);
        System.out.println("--------------------------");
        System.out.println("Total = " + grandTotal);
        System.out.println("--------------------------");
        
        
	}
}
