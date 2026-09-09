package behavioural.iterator;

import java.util.List;
import java.util.Arrays;
import java.util.Iterator;

// Book class
class Book {
    private String title;

    public Book(String title) {
        this.title = title;
    }

    public String getTitle() {
        return title;
    }
}

// Concrete Iterator implementing the standard Iterator interface
class BookIteratorImpl implements Iterator<Book> {
    private List<Book> books;
    private int position = 0;

    public BookIteratorImpl(List<Book> books) {
        this.books = books;
    }

    @Override
    public boolean hasNext() {
        return position < books.size();
    }

    @Override
    public Book next() {
        return books.get(position++);
    }
}

// Library class implementing the Iterable interface
class Library implements Iterable<Book> {
    private List<Book> books;

    public Library(List<Book> books) {
        this.books = books;
    }

    @Override
    public Iterator<Book> iterator() {
        return new BookIteratorImpl(books);
    }
}

// Client code
public class LibraryClient {
    public static void main(String[] args) {
        List<Book> books = Arrays.asList(new Book("Book1"), new Book("Book2"), new Book("Book3"));
        Library library = new Library(books);
        Iterator<Book> iterator = library.iterator();

        while (iterator.hasNext()) {
            System.out.println("Reading: " + iterator.next().getTitle());
        }
    }
}
