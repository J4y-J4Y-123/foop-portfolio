import java.util.Scanner;

public class DelaRama{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int numPacks = sc.nextInt();sc.nextLine();
        String cusName = sc.nextLine();
        double cashGiven = sc.nextDouble();

        //Calculations
        double totalWeight = (double) 0.35 * numPacks;
        int TW = (int) totalWeight;
        int fullBoxes = numPacks / 8;
        int extraPacks = numPacks % 8;
        double totalCost = numPacks * 85.00;
        double change = cashGiven - totalCost;
        boolean exPayment = cashGiven <= totalCost;
        //output
        System.out.printf("Customer: %s%n", cusName);
        System.out.printf("Packs: %d%n", numPacks);
        System.out.printf("Total Weight: %d kg%n", TW);
        System.out.printf("Full Boxes: %d%n", fullBoxes);
        System.out.printf("Extra Packs: %d%n", extraPacks);
        System.out.printf("Total Cost: P%.2f%n", totalCost);
        System.out.printf("Cash: P%.2f%n", cashGiven);
        System.out.printf("Change: P%.2f%n", change);
        System.out.printf("Exact Payment: %b%n", exPayment);

    }
}