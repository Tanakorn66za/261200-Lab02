    //680610751 Tanakorn Ampukanon
    public class Book {
    String title ;
    String author;
    double price;

    public Book() {
        this("Unknown title","Unknown author",0.0);

    }
    public Book(String title, String author, double price) {
        this.title = title;
        this.author = author;
        if (price > 0) {
        this.price = price;
    }
        // TODO: Complete the rest of this constructor.
    }
    public String getDetails() {
        return "Title : " + this.title + "\nAuthor : " + this.author + "\nPrice : " + this.price + "\n";
    }
    public void updatePrice(double newPrice) {
        if (newPrice > 0) {
            this.price = newPrice;
            System.out.println("New price is " + this.price);
        }
    }
    public void applyDiscount(double discountPercent) {
        if (discountPercent <= 0.00 || discountPercent >= 100.00) {
            System.out.println("Error: Invalid discount percentage (" + discountPercent + ")");
            return;
            }
        this.price = this.price * (1 - discountPercent / 100);
        System.out.println("Applied " + discountPercent + "% discount. New price: " + this.price);
        }
    }
