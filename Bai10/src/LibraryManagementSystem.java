import java.util.*;
public class LibraryManagementSystem {
    public static void main(String[] args){
        System.out.println("HE THONG QUAN LY DA PHUONG TIEN");
        Library library = new Library("Thu vien trung tam");
        LibrarySection<Book> bookSection = new LibrarySection<>("Khu vuc sach");
        LibrarySection<DVD> dvdSection = new LibrarySection<>("Khu vuc dia DVD");
        library.addSection("Sach", bookSection);
        library.addSection("DVD", dvdSection);
        System.out.println("Them tai lieu vao khu vuc:");
        
        Book book1 = new Book("B001", "Dac nhan tam", "Dale Carnegie", 320);
        Book book2 = new Book("B002", "Nha gia kim", "Paulo Coelho", 208);
        Book book3 = new Book("B003", "Clean Code", "Robert C. Martin", 464);
        Book book4 = new Book("B004", "Java: Basic coding", "Nguyễn Văn A", 500);
        
        bookSection.addItem(book1);
        bookSection.addItem(book2);
        bookSection.addItem(book3);
        bookSection.addItem(book4);
        Book duplicateBook = new Book("B001", "Sách Trùng", "Tác giả X", 100);
        bookSection.addItem(duplicateBook);
        
        System.out.println();
        DVD dvd1 = new DVD("D001", "Inception", "Christopher Nolan", 148);
        DVD dvd2 = new DVD("D002", "The Matrix", "Lana Wachowski", 136);
        DVD dvd3 = new DVD("D003", "Interstellar", "Christopher Nolan", 169);
        DVD dvd4 = new DVD("D004", "Parasite", "Bong Joon-ho", 132);
        
        dvdSection.addItem(dvd1);
        dvdSection.addItem(dvd2);
        dvdSection.addItem(dvd3);
        dvdSection.addItem(dvd4);

        System.out.println("Xoa tai lieu:");
        bookSection.removeItem("B002"); 
        dvdSection.removeItem("D003");  
        bookSection.removeItem("B999");

        Book foundBook = bookSection.findById("B003");
        if (foundBook != null) {
            System.out.println("Tim thay sach theo ID B003:");
            System.out.println("  " + foundBook.getDetails());
        }
        DVD foundDVD = dvdSection.findById("D001");
        if (foundDVD != null) {
            System.out.println("Tim thay DVD theo ID D001:");
            System.out.println("  " + foundDVD.getDetails());
        }
        List<Book> booksWithJava = bookSection.searchByTitle("Java");
        System.out.println("Sach co chua tu 'Java':");
        for (Book book : booksWithJava) {
            System.out.println("  - " + book.getDetails());
        }
        
    }
}