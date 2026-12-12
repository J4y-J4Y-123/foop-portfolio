import java.util.Scanner;

public class DelaRama{
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        String itemName = sc.nextLine();
        double price = sc.nextDouble();
        double saved = sc.nextDouble();
        
        double totalSaved = 0.0;
        int weeks = 0;
        while (totalSaved < price){
            weeks++;
            totalSaved += saved;
            System.out.printf("Week %d: P%.2f%n", weeks, totalSaved);
        }

        double extraMoney = totalSaved - price;
        
        System.out.printf("Item: %s%n", itemName);
        System.out.printf("Weeks Needed: %d%n", weeks);
        System.out.printf("Extra Money: P%.2f%n", extraMoney);
        sc.close();
    }
}