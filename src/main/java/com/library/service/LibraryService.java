package com.library.service;

import com.library.model.Book;
import com.library.storage.FileStorageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jakarta.annotation.PostConstruct;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class LibraryService {

    private final FileStorageService fileStorageService;
    private List<Book> books;

    @Autowired
    public LibraryService(FileStorageService fileStorageService) {
        this.fileStorageService = fileStorageService;
        this.books = new ArrayList<>();
    }

    /**
     * Load books from file on application startup
     */
    @PostConstruct
    public void init() {
        this.books = fileStorageService.loadBooks();
        System.out.println("Loaded " + books.size() + " books from file.");
    }

    /**
     * Get all books
     */
    public List<Book> getAllBooks() {
        return new ArrayList<>(books);
    }

    /**
     * Get a book by ID
     */
    public Optional<Book> getBookById(String id) {
        return books.stream()
                .filter(book -> book.getId().equals(id))
                .findFirst();
    }

    /**
     * Add a new book (CREATE)
     */
    public boolean addBook(Book book) {
        // Check for duplicate ID
        if (getBookById(book.getId()).isPresent()) {
            return false; // Duplicate ID
        }

        books.add(book);
        fileStorageService.saveBooks(books);
        fileStorageService.logAction("ADDED", book);
        return true;
    }

    /**
     * Update an existing book (UPDATE)
     */
    public boolean updateBook(String id, Book updatedBook) {
        Optional<Book> existingBook = getBookById(id);
        if (existingBook.isEmpty()) {
            return false; // Book not found
        }

        // Check if new ID is different and already exists
        if (!id.equals(updatedBook.getId()) && getBookById(updatedBook.getId()).isPresent()) {
            return false; // New ID already exists
        }

        Book book = existingBook.get();
        book.setId(updatedBook.getId());
        book.setTitle(updatedBook.getTitle());
        book.setAuthor(updatedBook.getAuthor());
        book.setAvailable(updatedBook.isAvailable());

        fileStorageService.saveBooks(books);
        fileStorageService.logAction("UPDATED", book);
        return true;
    }

    /**
     * Delete a book (DELETE)
     */
    public boolean deleteBook(String id) {
        Optional<Book> book = getBookById(id);
        if (book.isEmpty()) {
            return false; // Book not found
        }

        books.remove(book.get());
        fileStorageService.saveBooks(books);
        fileStorageService.logAction("DELETED", book.get());
        return true;
    }

    /**
     * Borrow a book (sets available to false)
     */
    public String borrowBook(String id) {
        Optional<Book> bookOpt = getBookById(id);
        if (bookOpt.isEmpty()) {
            return "Book not found!";
        }

        Book book = bookOpt.get();
        if (!book.isAvailable()) {
            return "Book is already borrowed!";
        }

        book.setAvailable(false);
        fileStorageService.saveBooks(books);
        fileStorageService.logAction("BORROWED", book);
        return "Book borrowed successfully!";
    }

    /**
     * Return a book (sets available to true)
     */
    public String returnBook(String id) {
        Optional<Book> bookOpt = getBookById(id);
        if (bookOpt.isEmpty()) {
            return "Book not found!";
        }

        Book book = bookOpt.get();
        if (book.isAvailable()) {
            return "Book is already available!";
        }

        book.setAvailable(true);
        fileStorageService.saveBooks(books);
        fileStorageService.logAction("RETURNED", book);
        return "Book returned successfully!";
    }

    /**
     * Toggle borrow/return status
     */
    public String toggleBookStatus(String id) {
        Optional<Book> bookOpt = getBookById(id);
        if (bookOpt.isEmpty()) {
            return "Book not found!";
        }

        Book book = bookOpt.get();
        if (book.isAvailable()) {
            return borrowBook(id);
        } else {
            return returnBook(id);
        }
    }

    /**
     * Search books by title, author, or ID
     */
    public List<Book> searchBooks(String query) {
        if (query == null || query.trim().isEmpty()) {
            return getAllBooks();
        }

        String lowerQuery = query.toLowerCase().trim();
        return books.stream()
                .filter(book ->
                        book.getId().toLowerCase().contains(lowerQuery) ||
                        book.getTitle().toLowerCase().contains(lowerQuery) ||
                        book.getAuthor().toLowerCase().contains(lowerQuery)
                )
                .collect(Collectors.toList());
    }

    /**
     * Get statistics
     */
    public int getTotalBooks() {
        return books.size();
    }

    public long getAvailableBooks() {
        return books.stream().filter(Book::isAvailable).count();
    }

    public long getBorrowedBooks() {
        return books.stream().filter(book -> !book.isAvailable()).count();
    }
}
