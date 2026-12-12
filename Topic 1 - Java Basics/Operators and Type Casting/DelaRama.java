public class DelaRama{
    public static void main(String[] args){
        
        int Hours = 4000/3600;
        int min = 400/60;
        int sec = 4000 - 3960;
        double Average = (85.00 + 90.00 + 78.00)/3;
        boolean noOfsecs = true; 
        
        
        System.out.println("4000 seconds = " + Hours + " hr "+ min + " min " + sec + " sec ");
        System.out.printf("Average of 85, 90, 78 = %.14f%n", Average);
        System.out.printf("Is 4000 even? %b%n", noOfsecs);
        
    }
}