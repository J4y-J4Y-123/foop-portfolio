import java.util.Scanner;

public class DelaRama{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String Name = sc.nextLine();
        double Weight = sc.nextDouble();
        double Height = sc.nextDouble();

        double Height1 = Height/100; 
        double BMI = Weight/(Height1 * Height1);
        boolean Normal = BMI >= 18.5 && BMI < 25.0;
        
        System.out.printf("Name: %s%n", Name);
        System.out.printf("Weight: %.2f kg%n", Weight);
        System.out.printf("Height: %.2f m%n", Height1);
        System.out.printf("BMI: %.2f%n", BMI);
        System.out.printf("Normal BMI: %b%n", Normal);
        
    }
}