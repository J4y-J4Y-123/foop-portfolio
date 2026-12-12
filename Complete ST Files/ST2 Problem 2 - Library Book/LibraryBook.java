public class LibraryBook{
    private String Title;
    private String author;
    private int copies;
    private int borrowed;

    public LibraryBook(String Title, String author, int copies){
        this.Title = Title;
        this.author = author;
        this.copies = copies;
        this.borrowed = 0;
    }
    
    public String getTitle(){
        return Title;
    }
    
    public int getAvailable(){
        return copies - borrowed;
    }
    
    public boolean borrow(){
        if ( borrowed >= copies ){
        return false;
        } else {
        borrowed++;
        return true;
    }
    }

    public boolean returnBook(){
        if (borrowed == 0){
            return false;
        } else {
            borrowed--;
            return true;
        }
    }
    
    public void showInfo(){
        System.out.printf("%s by %s: %d of %d available%n", Title, author, getAvailable(), copies);
    }
    
}