package com.library.storage;

import com.library.model.Book;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

@Component
public class FileStorageService {

    @Value("${library.storage.books-file}")
    private String booksFilePath;

    @Value("${library.storage.history-file}")
    private String historyFilePath;

    private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    /**
     * Load all books from the books.txt file
     */
    public List<Book> loadBooks() {
        List<Book> books = new ArrayList<>();
        File file = new File(booksFilePath);

        if (!file.exists()) {
            try {
                file.createNewFile();
                // Create with sample data
                initializeSampleData();
            } catch (IOException e) {
                System.err.println("Error creating books file: " + e.getMessage());
            }
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                // Skip empty lines and comment lines starting with #
                if (!line.trim().isEmpty() && !line.trim().startsWith("#")) {
                    Book book = Book.fromFileFormat(line);
                    if (book != null) {
                        books.add(book);
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("Error loading books: " + e.getMessage());
        }

        return books;
    }

    /**
     * Save all books to the books.txt file
     */
    public void saveBooks(List<Book> books) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(booksFilePath))) {
            // Write header
            writer.write("# Library Management System - Books Database");
            writer.newLine();
            writer.write("# Format: ID|Title|Author|Available(true/false)");
            writer.newLine();
            writer.write("# Example: B001|The Great Gatsby|F. Scott Fitzgerald|true");
            writer.newLine();
            // Write books
            for (Book book : books) {
                writer.write(book.toFileFormat());
                writer.newLine();
            }
        } catch (IOException e) {
            System.err.println("Error saving books: " + e.getMessage());
        }
    }

    /**
     * Log a borrow/return action to history.txt
     */
    public void logAction(String action, Book book) {
        try {
            File file = new File(historyFilePath);
            if (!file.exists()) {
                file.createNewFile();
            }

            String timestamp = LocalDateTime.now().format(formatter);
            String logEntry = "[%s] %s - Book ID: %s, Title: '%s', Author: '%s'%n".formatted(
                    timestamp, action, book.getId(), book.getTitle(), book.getAuthor());

            Files.write(Path.of(historyFilePath), logEntry.getBytes(),
                    StandardOpenOption.APPEND);
        } catch (IOException e) {
            System.err.println("Error logging action: " + e.getMessage());
        }
    }

    /**
     * Initialize with sample data if file is empty
     */
    private void initializeSampleData() {
        List<Book> sampleBooks = new ArrayList<>();
        sampleBooks.add(new Book("B001", "The Great Gatsby", "F. Scott Fitzgerald", true));
        sampleBooks.add(new Book("B002", "To Kill a Mockingbird", "Harper Lee", true));
        sampleBooks.add(new Book("B003", "1984", "George Orwell", true));
        sampleBooks.add(new Book("B004", "Pride and Prejudice", "Jane Austen", true));
        sampleBooks.add(new Book("B005", "The Catcher in the Rye", "J.D. Salinger", true));
        sampleBooks.add(new Book("B006", "The Hobbit", "J.R.R. Tolkien", false));
        sampleBooks.add(new Book("B007", "Harry Potter and the Sorcerer's Stone", "J.K. Rowling", true));
        sampleBooks.add(new Book("B008", "The Lord of the Rings", "J.R.R. Tolkien", false));
        sampleBooks.add(new Book("B009", "Animal Farm", "George Orwell", true));
        sampleBooks.add(new Book("B010", "Brave New World", "Aldous Huxley", true));

        saveBooks(sampleBooks);
    }
}
