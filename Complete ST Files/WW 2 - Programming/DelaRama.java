import java.util.Scanner;

public class DelaRama{
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        
        //User Input//
        double firstkilo = 13.00;
        int numPass = sc.nextInt();sc.nextLine();
        double fare = 0;
        double discountFare = 0;
        
        //Conditional Statement//
        int PassNum = 1;
        double grandTotal = 0;
        
        while (numPass >= PassNum){
            char passType = sc.nextLine().charAt(0);
            double distanceCovered = sc.nextDouble();sc.nextLine();
            
            if (distanceCovered <= 4.00) {
                fare = firstkilo;
            } else {
                fare = firstkilo + ((distanceCovered - 4.00) * 1.80);
            }
            
            if (passType == 'S' || passType == 'C' || passType == 'P') {
                discountFare = fare * 0.80;
            } else {
                discountFare = fare;
            }
            
            String typeName;
            if (passType == 'S'){
                typeName = "Student";
            } else if (passType == 'C'){
                typeName = "Senior Citizen";
            } else if (passType == 'P'){
                typeName = "PWD";
            } else {
                typeName = "Regular";
            }
            
            System.out.printf("Passenger %d: %s, %.1f km, P%.2f%n", PassNum, typeName, distanceCovered, discountFare);
            grandTotal += discountFare;
            PassNum++;
        }
         //calculation
        System.out.printf("Total Fare: P%.2f",grandTotal);
        sc.close();
    }
}