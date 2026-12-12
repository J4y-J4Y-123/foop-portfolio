import java.util.Scanner;

public class DelaRama{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int numStudents = sc.nextInt();
        int fullyPaid = 0;
        int partiallyPaid = 0;
        int unPaid = 0;
        double total = 0;

        //User Input
        //Highest to lowest order
        int studentNo = 1;
        while (numStudents >= studentNo){
            double received = sc.nextDouble();
            
            
            if (received >= 350.00){
                System.out.printf("Student %d: P%.2f Fully Paid%n",studentNo, received);
                fullyPaid++;
                total += received;
            } else if (received > 0.00 && received < 350.00){
                System.out.printf("Student %d: P%.2f Partial%n", studentNo, received);
                partiallyPaid++;
                total += received;
            } else if(received == 0.00) {
                System.out.printf("Student %d: P%.2f Unpaid%n", studentNo, received);
                unPaid++;
            } else if(received < 0.00) {
                System.out.printf("Student %d: Invalid Amount%n", studentNo);
            }
        
            studentNo++;
        }    

        //Output
        System.out.printf("Fully Paid: %d%n", fullyPaid);
        System.out.printf("Partial: %d%n", partiallyPaid);
        System.out.printf("Unpaid: %d%n", unPaid);
        System.out.printf("Total Collected: P%.2f%n", total);
        System.out.printf("Remaining Balance: P%.2f%n", (numStudents * 350.00) - total);
        sc.close();
}
}