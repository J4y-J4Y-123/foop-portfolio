import java.util.Scanner;
public class DelaRama{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        double price = input.nextDouble();
        int quantity = input.nextInt();
        double cash = input.nextDouble();
        double total = price * quantity;
        double change = cash - total;
        
        //Outputs
        System.out.printf("Total: P%.2f%n", total);
        System.out.printf("Cash: P%.2f%n", cash);
        System.out.printf("Change: P%.2f%n", change);
        input.close();
    }
}