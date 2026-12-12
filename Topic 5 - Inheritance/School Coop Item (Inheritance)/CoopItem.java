public class CoopItem {
    private String name;
    private double price; 
    
    public CoopItem(String name, double price){
        this.name = name;
        this.price = price;
    }
    
    public String getName(){
        return name;
    }
    
    public double getPrice(){
        return price;
    }
    
    public void setPrice(double price) {
        if (price > 0){
            this.price = price;
        }
    }
    
    public void showInfo(){
        System.out.println("Item: " + name);
        System.out.printf("Price: P%.2f%n", price);
    }
}