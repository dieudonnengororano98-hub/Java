import model.Book;
import model.LibraryMember;
import system.Library;

public class Main {
    public static void main(String[] args) {
        Library library = new Library();

        Book book1 = new Book("Clean Code", "Robert Martin", "111");
        Book book2 = new Book("Effective Java", "Joshua Bloch", "222");
        Book book3 = new Book("Head First Java", "Kathy Sierra", "333");

        library.addBook(book1);
        library.addBook(book2);
        library.addBook(book3);

        LibraryMember anna = new LibraryMember("Anna", 1);
        LibraryMember mikko = new LibraryMember("Mikko", 2);

        library.addMember(anna);
        library.addMember(mikko);

        library.borrowBook(anna, book1);
        library.returnBook(anna, book1);

        library.reserveBook(anna, book2);
        library.reserveBook(mikko, book2);
        library.borrowBook(mikko, book2);
        library.displayReservedBooks(anna);
        library.cancelReservation(anna, book2);
        library.displayReservedBooks(anna);
    }
}