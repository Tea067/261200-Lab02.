//680610750
public class Book {
    String title;
    String author;
    double price;

    public Book() {
        this("Unknown title", "Unknown author", 0.0);
    }

    public Book(String title, String author, double price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }

    public String getDetails(){
        return "Title:" + this.title + "\n" +
                "Author:" + this.author + "\n" +
                "Price:" + this.price;
    }

    public void updatePrice(double newPrice) {
        this.price = newPrice;
    }

    public void applyDiscount(double discount){
        if ( discount <= 0 || discount >= 100 ){
            System.out.println("Invalid discount percentage");
            return;
        }
        double dPrice = price - (price * discount/100);
        price = dPrice;
        System.out.println("Discounted " + discount + "%");
        System.out.println("Discounted price " + dPrice);
    }
}
