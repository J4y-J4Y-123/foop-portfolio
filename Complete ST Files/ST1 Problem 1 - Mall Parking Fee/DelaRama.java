import java.util.Scanner;

public class DelaRama{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        //User Input
        String plateNo = sc.nextLine();
        char vehType = sc.next().charAt(0);sc.nextLine();
        int numHours = sc.nextInt();
        
       
        //condition
        switch (vehType){
            case 'C':
            case 'M':
                break;
            default:
                System.out.println("Invalid vehicle type.");
            return;
        }
        
         //Output
        System.out.printf("Plate Number: %s%n", plateNo);
        
        switch (vehType){
            case 'C':
                System.out.printf("Vehicle: Car %n");
                break;
            case 'M':
                System.out.printf("Vehicle: Motorcycle %n");
                break;
        }
        
        System.out.printf("Hours Parked: %d%n", numHours);
        
        double parkingFee;
        if (numHours <= 3){
            if (vehType == 'C'){
            parkingFee = 50.00; 
        } else {
            parkingFee = 30.00;
        }
    } else {
        double base;
    if (vehType == 'C'){
        base = 50.00;
    } else {
        base = 30.00;
    }
        double extra;
    if (vehType == 'C'){
        extra = (numHours - 3) * 20.00;
    } else {
        extra = (numHours - 3) * 10.00;
    }
    parkingFee = base + extra;
    }
    System.out.printf("Parking Fee: P%.2f%n", parkingFee);
        
        double OvNiFee;
        if (numHours > 12){
            OvNiFee = 150.00;
        } else {
            OvNiFee = 0.00;
        }
        System.out.printf("Overnight Fee: P%.2f%n", OvNiFee);
        
        double total = parkingFee + OvNiFee;
        System.out.printf("Total: P%.2f%n", total);
    }
}