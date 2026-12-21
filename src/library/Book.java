package library;

public class Book {
    private String title;
    private double price;
    private int copies;

    private static int totalBooks = 0;

    public Book() {
        this.title = "No title";
        this.price = 0;
        this.copies = 0;
        totalBooks++;
    }

    public Book(String title, double price, int copies) {
        this.title = title;
        this.price = price;
        this.copies = copies;
        totalBooks++;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if (price >= 0) {
            this.price = price;
        } else {
            System.out.println("Price can not be negative!");
        }
    }

    public int getCopies() {
        return copies;
    }

    public void setCopies(int copies) {
        this.copies = copies;
    }

    public boolean isAvailable() {
        return copies > 0;
    }

    public void takeCopy() {
        if (copies > 0) {
            copies--;
        }
    }

    public void printInfo() {
        System.out.println("Book: " + title + ", price: " + price + ", copies: " + copies);
    }

    public static int getTotalBooks() {
        return totalBooks;
    }
}
