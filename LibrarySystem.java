import java.util.Stack;

public class LibrarySystem {
    private Stack<String> borrowedBooks = new Stack<>();

    public void borrowBook(String studentId, String bookISBN) {
        borrowedBooks.push(studentId + " borrowed " + bookISBN);
        System.out.println(studentId + " borrowed " + bookISBN);
    }

    public void returnBook() {
        if (!borrowedBooks.isEmpty()) {
            System.out.println("Returning: " + borrowedBooks.pop());
        } else {
            System.out.println("No books to return.");
        }
    }
}
