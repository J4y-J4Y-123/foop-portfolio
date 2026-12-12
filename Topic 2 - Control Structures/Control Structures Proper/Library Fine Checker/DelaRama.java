import java.util.Scanner;

public class DelaRama{
    public static void main(String[]args){
        //Input
        Scanner sc = new Scanner(System.in);
        String name = sc.nextLine();
        char bookType = sc.next().charAt(0);
        int numDays = sc.nextInt();
        
        //Output
        System.out.println("Borrower: " + name);
        System.out.println("Days Overdue: " + numDays);

        //conditional statements
        double ratePerDay;
        if (bookType == 'R'){
            ratePerDay = 20.00;
        } else if (bookType == 'F'){
            ratePerDay = 10.00;
        } else {
            ratePerDay = 5.00;
        }
        System.out.printf("Fine: P%.2f%n", ratePerDay * numDays);
        
        String borrow;
        if ((ratePerDay * numDays) >= 100.00){
            borrow = "Suspended";
        } else {
            borrow = "Allowed";
        }
        System.out.println("Borrowing: "+ borrow);
    }
}