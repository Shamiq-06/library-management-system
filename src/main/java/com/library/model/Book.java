package com.library.model;

import java.util.Objects;

public class Book {
    private String id;
    private String title;
    private String author;
    private boolean available;

    public Book() {
        this.available = true;
    }

    public Book(String id, String title, String author, boolean available) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.available = available;
    }

    // Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Book book = (Book) o;
        return Objects.equals(id, book.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "Book{" +
                "id='" + id + '\'' +
                ", title='" + title + '\'' +
                ", author='" + author + '\'' +
                ", available=" + available +
                '}';
    }

    // Convert to file format (CSV-like)
    public String toFileFormat() {
        return id + "|" + title + "|" + author + "|" + available;
    }

    // Parse from file format
    public static Book fromFileFormat(String line) {
        String[] parts = line.split("\\|");
        if (parts.length == 4) {
            return new Book(parts[0], parts[1], parts[2], Boolean.parseBoolean(parts[3]));
        }
        return null;
    }
}
