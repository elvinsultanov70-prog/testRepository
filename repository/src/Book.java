public class Book {
    private static int  totalBooks = 0;

    private String title;
    private String author;
    private int year;
    private double price;
    private boolean isAvailable;

    public Book(){
        this("No name","No author",0,0.0,true);
    }
    public Book(String title,String author,int year,double price,boolean isAvailable){
        this.title = title;
        this.author = author;
        this.year = year;
        this.price = price;
        this.isAvailable = isAvailable;
        totalBooks++;
    }
    //actions

    public String getBookDescription(){
        return title + " by "+ author + "(" + year + ")" + ", " + (isAvailable? "available": "borrowed");
    }
    public int getAgeOfBook(int currentYear){
        return currentYear - year;
    }

    public boolean borrow(){
        if(!isAvailable){
            return false;
        }
        isAvailable = false;
        return true;
    }

    public boolean giveBack(){
        return isAvailable = true;
    }
    //setters
    public void setTitle(String title){
        if(title == null || title.isBlank()) {
            System.out.println("Title cant be empty");
            return;
        }
        this.title=title;
    }
    public void setAuthor(String author){
        if(author == null || author.isBlank()) {
            System.out.println("Author must exist");
            return;
        }
        this.author = author;
    }
    public void setYear(int year){
        if(year < 1000 || year >2026){
            System.out.println("Unavailable year");
            return;
        }
        this.year = year;
    }
    public void setPrice(double price){
        if(price < 0){
            System.out.println("Price cant be negative");
            return;
        }
        this.price = price;
    }
    public void setAvailable(boolean isAvailable){
        this.isAvailable = isAvailable;
    }

    //getters
    public String getTitle(){
        return this.title;
    }
    public String getAuthor(){
        return this.author;
    }
    public int getYear(){
        return this.year;
    }
    public double getPrice(){
        return this.price;
    }
    public boolean getAvailable(){
        return this.isAvailable;
    }
    public static int getTotalBooks(){
        return totalBooks;
    }

}
