import java.util.Scanner;

public class DelaRama{
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        final double PRICE_SOLD = 15.00;
        final double SOLD_OUT = 120.00;
        int numDays = sc.nextInt();

        int totalPieces = 0;
        int soldOutDays = 0;
        int day = 1;
        do {
            int pieces = sc.nextInt();
            System.out.println("Day " + day +  ": " + pieces + " pieces");
            totalPieces += pieces; // totalPieces + pieces = totalPieces(?)
            if (pieces >= SOLD_OUT){
                soldOutDays++;
            }
            day++;
        } while (day <= numDays);
        
        double sales = totalPieces * PRICE_SOLD;
        double average = (double) totalPieces / numDays;
        System.out.println("Total Pieces: " + totalPieces);
        System.out.printf("Total Sales: P%.2f%n", sales);
        System.out.printf("Average per Day: %.2f%n", average);
        System.out.printf("Sold-Out Days: %d", soldOutDays);
    }
}