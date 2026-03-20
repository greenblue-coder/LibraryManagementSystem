package library;

public class Book {
    private int bid;
    private String title;
    private String author;
    private String category;
    private String status;
    private String isbn;
    private String purchaseDate;
    private String shelfLocation;

    
    public Book() {
        this.bid = 0;
        this.title = "";
        this.author = "";
        this.category = "";
        this.status = "Available";
        this.isbn = "";
        this.purchaseDate = "";
        this.shelfLocation = "";
    }

    // Getters and Setters (Professor's style)
    public int getBid() { return bid; }
    public void setBid(int bid) { this.bid = bid; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }
    public String getPurchaseDate() { return purchaseDate; }
    public void setPurchaseDate(String purchaseDate) { this.purchaseDate = purchaseDate; }
    public String getShelfLocation() { return shelfLocation; }
    public void setShelfLocation(String shelfLocation) { this.shelfLocation = shelfLocation; }
}
