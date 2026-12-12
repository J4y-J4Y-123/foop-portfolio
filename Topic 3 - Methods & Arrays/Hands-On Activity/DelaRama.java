import java.util.Scanner;
 
public class DelaRama{
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        //inputs
        int[] number = new int[5];
        
        //Array
        for (int i = 0; i < 5; i++){
            number[i] = sc.nextInt();
        }
    
        System.out.printf("Your favorite numbers are:%n");

        for (int i = 0; i < 5; i++){
            System.out.printf("Number %d: %d%n", i+1, number[i]);
        }
    }
}