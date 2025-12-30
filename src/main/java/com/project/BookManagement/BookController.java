package com.project.BookManagement;

import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/books")
public class BookController {

    private List<Book> books = new ArrayList<>();

    // CREATE
    @PostMapping
    public String addBook(@RequestBody Book book) {
        books.add(book);
        return "Book added successfully";
    }

    // READ
    @GetMapping
    public List<Book> getAllBooks() {
        return books;
    }

    // UPDATE
    @PutMapping("/{id}")
    public String updateBook(@PathVariable int id, @RequestBody Book updatedBook) {
        for (Book book : books) {
            if (book.getId() == id) {
                book.setTitle(updatedBook.getTitle());
                book.setAuthor(updatedBook.getAuthor());
                return "Book updated successfully";
            }
        }
        return "Book not found";
    }

    // DELETE
    @DeleteMapping("/{id}")
    public String deleteBook(@PathVariable int id) {
        boolean removed = books.removeIf(book -> book.getId() == id);
        return removed ? "Book deleted successfully" : "Book not found";
    }
}
