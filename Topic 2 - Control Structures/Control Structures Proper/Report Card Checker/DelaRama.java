import java.util.Scanner;

public class DelaRama{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String name = sc.nextLine();
        double quarter1 = sc.nextDouble();
        double quarter2 = sc.nextDouble();
        double quarter3 = sc.nextDouble();
        double quarter4 = sc.nextDouble();
        double average = (quarter1 + quarter2 + quarter3 + quarter4)/4;
        
        //outputs//
        System.out.printf("Name: %s%n", name);
        System.out.printf("Average: %.2f%n", average);
        //conditional statements//
        String desc;
        if (average >= 90){
            desc = "Outstanding";
        } else if (average >= 85 ){
            desc = "Very Satisfactory";
        } else if (average >= 80 ){
            desc = "Satisfactory";
        } else if (average >= 75 ){
            desc = "Fairly Satisfactory";
        } else {
            desc = "Did Not Meet Expectations";
        }
        System.out.println("Descriptor: "+ desc);
        
        String remarks;
        if (average >= 75){
            remarks = "Passed";
        } else {
            remarks = "Failed";
        }
        System.out.println("Remarks: "+ remarks);
        
        String honors;
        if (average >= 98){
            honors = "With Highest Honors";
        } else if (average >= 95 ){
            honors = "With High Honors";
        } else if (average >= 90 ){
            honors = "With Honors";
        } else {
            honors = "None";
        }
        System.out.println("Honor: "+ honors);
    }
}