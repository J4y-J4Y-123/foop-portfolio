import java.util.Scanner;

public class DelaRama{
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        //inputs
        System.out.print("How many grades will you input?");
        int numberofArrays = sc.nextInt();
        int[] number = new int[numberofArrays];
        int passed = 0;
        int failed = 0;
        
        for (int i = 0; i < numberofArrays; i++){
            System.out.printf("Enter grade %d:", i+1);
            number[i] = sc.nextInt();
        }
        
        for (int i = 0; i < numberofArrays; i++){
            if (number[i] >= 75){
            passed++;
            } else {
                failed++;
            }
        }
        System.out.printf("Results:%n");
        System.out.printf("Pass: %d%n", passed);
        System.out.printf("Fail: %d%n", failed);
    }
}