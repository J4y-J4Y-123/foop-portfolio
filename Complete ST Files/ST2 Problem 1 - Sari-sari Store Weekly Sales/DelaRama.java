import java.util.Scanner;

public class DelaRama {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        //inputs
        String[] days = {"Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday"};
        double[] sales = new double[7];
        
        //Array
        for (int i = 0; i < 7; i++){
            sales[i] = sc.nextDouble();
        }
        
        for (int i = 0; i < 7; i++){
            System.out.printf("%s: P%.2f%n", days[i], sales[i]);
        }
        
        double total = getTotal(sales);
        double avg = getAverage(sales);
        int best = getBestDay(sales);
        
        int below = 0;
        for (int i = 0; i<7;i++){
            if (sales[i] < avg){
            below++;
        }
        }
        System.out.printf("Total: P%.2f%n", total);
        System.out.printf("Average: P%.2f%n", avg);
        System.out.printf("Best Day: %s (P%.2f)%n", days[best], sales[best]);
        System.out.println("Days Below Average: "+ below);
        sc.close();
    }
        public static double getTotal(double[] sales){
            double t = 0;
            for (int i = 0; i < sales.length; i++){
                t += sales[i];
            }
            return t;
        }
        
        public static double getAverage(double[] sales){
            return getTotal(sales) / sales.length;
        
        }
        
        public static int getBestDay(double[] sales) {
            int best = 0;
            for (int i = 1; i< sales.length; i++){
                if (sales[i] > sales[best]){
                    best = i;
                }
            }
            return best;
    }
}