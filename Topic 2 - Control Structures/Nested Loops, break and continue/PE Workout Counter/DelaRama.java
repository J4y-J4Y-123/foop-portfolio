import java.util.Scanner;

public class DelaRama{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String exercise = sc.nextLine();
        int numSets = sc.nextInt();
        int numReps = sc.nextInt();
        
        System.out.println("Exercise: " + exercise);
        
        int reps = 1;
        for (int setNo = 1; setNo <= numSets; setNo++){
            System.out.print("Set " + setNo + ": ");
            for (reps = 1; reps <= numReps; reps++){
            System.out.print(reps + " ");
            }
        }
        System.out.println("Total Reps: " + (numSets * numReps));
        sc.close();    
    }
}
