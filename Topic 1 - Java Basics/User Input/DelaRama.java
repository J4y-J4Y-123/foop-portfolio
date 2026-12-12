import java.util.Scanner;

public class DelaRama{
    public static void main(String[]args){
        Scanner input = new Scanner(System.in);
        System.out.print("Name: ");
        String name = input.nextLine();
        System.out.print("Written Work: ");
        double ww = input.nextDouble();
        System.out.print("Performance Task:");
        double pt = input.nextDouble();
       
        double gbe = (ww * 0.20)+(pt * 0.50);
        double esn = (75-gbe)/0.30;
        double hpg = (100 * 0.30)+gbe;
        final int PG = 75;
        
        System.out.printf("Name: %s%n", name);
        System.out.printf("Written Work: %.2f%n", ww);
        System.out.printf("Performance Task: %.2f%n", pt);
        System.out.printf("Grade Before Exam: %.2f%n", gbe);
        System.out.printf("Exam Score Needed: %.2f%n", esn);
        System.out.printf("Highest Possible Grade: %.2f%n", hpg);

    }
}