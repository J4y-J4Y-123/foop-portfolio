import java.util.Scanner;

public class DelaRama{
    public static void main(String[] args){
    Scanner sc = new Scanner(System.in);    
    
    String Name = sc.nextLine();
    int numPeople = sc.nextInt(); sc.nextLine();
    int travelTime = sc.nextInt(); sc.nextLine();
    int budgetPerPers = sc.nextInt(); sc.nextLine();
    
    //calculations
    double boatFare = (numPeople * 30.00)*2;
    double entranceFee = (numPeople * 150.00);
    double cottage = 1500.00;
    double totalCost = boatFare + entranceFee + cottage;
    double perPerson = totalCost / numPeople;
    int travelTimehr = (int) travelTime / 60;
    int travelTimemin = (int) travelTime % 60;
    boolean wInbudg = perPerson <= budgetPerPers;
    
    
    //outputs
    System.out.println("Day Trip to \"Island Garden City of Samal\"");
    System.out.printf("Leader: %s%n", Name);
    System.out.printf("Group Size: %d%n", numPeople);
    System.out.printf("%-14s%12s%n","Item","Amount (P)");
    System.out.printf("%-14s%12.2f%n","Boat Fare", boatFare);
    System.out.printf("%-14s%12.2f%n","Entrance Fee", entranceFee);
    System.out.printf("%-14s%12.2f%n","Cottage", cottage);
    System.out.printf("%-14s%12.2f%n","Total", totalCost);
    System.out.printf("%-14s%12.2f%n", "Per Person", perPerson);
    System.out.printf("Travel Time: %d hr %d min%n", travelTimehr, travelTimemin );
    System.out.printf("Within Budget: %b", wInbudg);
    }
}
