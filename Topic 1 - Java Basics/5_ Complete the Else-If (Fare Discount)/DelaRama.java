import java.util.Scanner;

public class DelaRama{
    public static void main(String[] args){
        final double MINIMUM_FARE = 13.00;
        final double DISCOUNT = 0.20;
        Scanner input = new Scanner(System.in);
        char type = input.next().charAt(0);
        double fare;
        if (type == 'S'){
            System.out.println("Passenger: Student");
            fare = MINIMUM_FARE - MINIMUM_FARE * DISCOUNT;
        } else if (type == 'C') {
            System.out.println("Passenger: Senior Citizen");
            fare = MINIMUM_FARE - MINIMUM_FARE * DISCOUNT;
        } else if (type == 'P') {
            System.out.println("Passenger: PWD");
            fare = MINIMUM_FARE - MINIMUM_FARE * DISCOUNT;
        } else {
            System.out.println("Passenger: Regular");
            fare = MINIMUM_FARE;
        }
        System.out.printf("Fare: P%.2f%n", fare);
        input.close();
    }
}
