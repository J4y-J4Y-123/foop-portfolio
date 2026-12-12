public class CoopItem {
    
    private String name;
    private double price;
    private int stock; 
    
    public CoopItem(String name, double price, int stock){
        this.name = name;
        this.price = price;
        this.stock = stock;
    }
    
    public String getName(){
        return name;
    }
    
    public int getStock(){
        return stock;
    }
    
    public void setPrice(double price) {
        if (price > 0){
            this.price = price;
        }
    }
    
    public void showInfo(){
        System.out.println("Item: " + name);
        System.out.printf("Price: P%.2f%n", price);
        System.out.println("Stock: " + stock);
    }
}