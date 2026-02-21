package com.library.controller;

import com.library.model.Book;
import com.library.service.LibraryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
import java.util.Optional;

@Controller
public class LibraryController {

    private final LibraryService libraryService;

    @Autowired
    public LibraryController(LibraryService libraryService) {
        this.libraryService = libraryService;
    }

    /**
     * Dashboard - Display all books and statistics
     */
    @GetMapping("/")
    public String dashboard(Model model,
                          @RequestParam(required = false) String message,
                          @RequestParam(required = false) String messageType) {
        List<Book> books = libraryService.getAllBooks();
        
        model.addAttribute("books", books);
        model.addAttribute("totalBooks", libraryService.getTotalBooks());
        model.addAttribute("availableBooks", libraryService.getAvailableBooks());
        model.addAttribute("borrowedBooks", libraryService.getBorrowedBooks());
        model.addAttribute("newBook", new Book());
        
        if (message != null) {
            model.addAttribute("message", message);
            model.addAttribute("messageType", messageType != null ? messageType : "info");
        }
        
        return "index";
    }

    /**
     * Add a new book
     */
    @PostMapping("/add")
    public String addBook(@ModelAttribute Book book, RedirectAttributes redirectAttributes) {
        if (book.getId() == null || book.getId().trim().isEmpty()) {
            redirectAttributes.addAttribute("message", "Book ID is required!");
            redirectAttributes.addAttribute("messageType", "danger");
            return "redirect:/";
        }

        if (book.getTitle() == null || book.getTitle().trim().isEmpty()) {
            redirectAttributes.addAttribute("message", "Book title is required!");
            redirectAttributes.addAttribute("messageType", "danger");
            return "redirect:/";
        }

        if (book.getAuthor() == null || book.getAuthor().trim().isEmpty()) {
            redirectAttributes.addAttribute("message", "Book author is required!");
            redirectAttributes.addAttribute("messageType", "danger");
            return "redirect:/";
        }

        boolean success = libraryService.addBook(book);
        if (success) {
            redirectAttributes.addAttribute("message", "Book added successfully!");
            redirectAttributes.addAttribute("messageType", "success");
        } else {
            redirectAttributes.addAttribute("message", "Book with ID '" + book.getId() + "' already exists!");
            redirectAttributes.addAttribute("messageType", "danger");
        }
        
        return "redirect:/";
    }

    /**
     * Get book details for editing (returns JSON for AJAX)
     */
    @GetMapping("/edit/{id}")
    @ResponseBody
    public Book getBookForEdit(@PathVariable String id) {
        return libraryService.getBookById(id).orElse(null);
    }

    /**
     * Update an existing book
     */
    @PostMapping("/update")
    public String updateBook(@RequestParam String originalId,
                           @ModelAttribute Book book,
                           RedirectAttributes redirectAttributes) {
        if (book.getTitle() == null || book.getTitle().trim().isEmpty()) {
            redirectAttributes.addAttribute("message", "Book title is required!");
            redirectAttributes.addAttribute("messageType", "danger");
            return "redirect:/";
        }

        if (book.getAuthor() == null || book.getAuthor().trim().isEmpty()) {
            redirectAttributes.addAttribute("message", "Book author is required!");
            redirectAttributes.addAttribute("messageType", "danger");
            return "redirect:/";
        }

        boolean success = libraryService.updateBook(originalId, book);
        if (success) {
            redirectAttributes.addAttribute("message", "Book updated successfully!");
            redirectAttributes.addAttribute("messageType", "success");
        } else {
            redirectAttributes.addAttribute("message", "Failed to update book. Check if book exists or ID is duplicate.");
            redirectAttributes.addAttribute("messageType", "danger");
        }
        
        return "redirect:/";
    }

    /**
     * Delete a book
     */
    @GetMapping("/delete/{id}")
    public String deleteBook(@PathVariable String id, RedirectAttributes redirectAttributes) {
        boolean success = libraryService.deleteBook(id);
        if (success) {
            redirectAttributes.addAttribute("message", "Book deleted successfully!");
            redirectAttributes.addAttribute("messageType", "success");
        } else {
            redirectAttributes.addAttribute("message", "Book not found!");
            redirectAttributes.addAttribute("messageType", "danger");
        }
        
        return "redirect:/";
    }

    /**
     * Toggle borrow/return status
     */
    @GetMapping("/toggle/{id}")
    public String toggleBookStatus(@PathVariable String id, RedirectAttributes redirectAttributes) {
        String message = libraryService.toggleBookStatus(id);
        
        String messageType = message.contains("successfully") ? "success" : "warning";
        redirectAttributes.addAttribute("message", message);
        redirectAttributes.addAttribute("messageType", messageType);
        
        return "redirect:/";
    }

    /**
     * Search books
     */
    @GetMapping("/search")
    public String searchBooks(@RequestParam String query, Model model) {
        List<Book> books = libraryService.searchBooks(query);
        
        model.addAttribute("books", books);
        model.addAttribute("totalBooks", libraryService.getTotalBooks());
        model.addAttribute("availableBooks", libraryService.getAvailableBooks());
        model.addAttribute("borrowedBooks", libraryService.getBorrowedBooks());
        model.addAttribute("newBook", new Book());
        model.addAttribute("searchQuery", query);
        model.addAttribute("message", "Found " + books.size() + " book(s) matching '" + query + "'");
        model.addAttribute("messageType", "info");
        
        return "index";
    }
}
