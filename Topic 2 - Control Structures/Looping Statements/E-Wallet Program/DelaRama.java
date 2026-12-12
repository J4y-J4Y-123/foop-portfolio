import java.util.Scanner;

public class DelaRama{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        double balance = sc.nextDouble();
        
        while (true) {
            int decision = sc.nextInt();
            
            switch (decision) {
                case 1: 
                    double cashIn = sc.nextDouble();
                    balance += cashIn;
                    System.out.printf("Cash In: P%.2f | Balance: P%.2f%n", cashIn, balance);
                    break;
                
                case 2:
                    double pay = sc.nextDouble();
                        if (pay > balance) {
                            System.out.printf("Payment declined. Not enough balance.%n");
                            
                        } else {
                            balance -= pay;
                            System.out.printf("Payment: P%.2f | Balance: P%.2f%n", pay, balance);
                        }
                        break;
                        
                    case 3:
                        System.out.printf("Balance: P%.2f%n", balance);
                        break;
                        
                    case 4:
                        System.out.println("Thank you!");
                        System.out.printf("Final Balance: P%.2f%n", balance);
                        return;
                        
                    default: 
                        System.out.printf("Invalid choice%n");
                        break;
            }
        }
    }
}