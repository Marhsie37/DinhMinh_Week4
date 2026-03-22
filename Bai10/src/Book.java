class Book extends MediaItem{
    private String author;
    private int pages;
    public Book(String id, String title, String author, int pages) {
        super(id, title);
        this.author = author;
        this.pages = pages;
    }
    
    public String getAuthor() {
        return author;
    }
    
    public int getPages() {
        return pages;
    }
    
    public String getDetails() {
        return title + " - " + author + " - " + pages + " trang";
    }
    
    public String toString() {
        return super.toString() + ", Author: " + author + ", Pages: " + pages;
    }
}