import java.util.Scanner;

public class DelaRama{
    public static void main(String []args){
    Scanner sc = new Scanner(System.in);
    int NoOfShirts = sc.nextInt();sc.nextLine();
    String BuyerName = sc.nextLine();
    char SizeOfShirt = sc.next().charAt(0);
    double AmountPaid = sc.nextDouble();
    
    //Calculations//
    int PacksOfFive = (NoOfShirts / 5);
    int LooseShirt = NoOfShirts%5;
    double totalCost = (NoOfShirts * 285.00);
    double Left2Pay = totalCost - AmountPaid;
    double inPercent = (AmountPaid/totalCost) * 100;
    int iNpercent = (int) inPercent;
    boolean fullyPaid = AmountPaid >= totalCost;
    
    //Displayed Output//
    System.out.println("Buyer: " + BuyerName);
    System.out.printf("Size: %c%n", SizeOfShirt);
    System.out.printf("Shirts: %d%n", NoOfShirts);
    System.out.printf("Packs of 5: %d%n", PacksOfFive );
    System.out.printf("Loose Shirts: %d%n", LooseShirt );
    System.out.printf("Total Cost: P%.2f%n", totalCost);
    System.out.printf("Amount Paid:P%.2f%n", AmountPaid);
    System.out.printf("Balance: P%.2f%n", Left2Pay);
    System.out.printf("Percent Paid: %d%%%n", iNpercent);
    System.out.printf("Fully Paid: %b%n", fullyPaid);
    }
}