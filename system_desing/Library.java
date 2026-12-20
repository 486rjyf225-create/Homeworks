package system_desing;

/** Represents a library storing books in an array. */
public class Library {
    protected String libraryName;
    private Book[] books;
    private int count;

    /** Creates a Library with a name and book capacity. */
    public Library(String libraryName, int capacity) {
        this.libraryName = libraryName;
        this.books = new Book[capacity];
        this.count = 0;
    }

    /** Adds a book to the library. */
    public void addBook(Book book) {
        if (book == null) {
            return;
        }
        if (count < books.length) {
            books[count++] = book;
        } else {
            System.out.println("Library is full: " + libraryName);
        }
    }

    /** Prints all books currently in the library. */
    void showBooks() {
        System.out.println("Books in " + libraryName + ":");
        for (int i = 0; i < count; i++) {
            System.out.println("  " + books[i]);
        }
    }
}
