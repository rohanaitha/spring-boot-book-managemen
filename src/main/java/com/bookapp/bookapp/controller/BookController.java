package com.bookapp.bookapp.controller;

import com.bookapp.bookapp.entity.Book;
import com.bookapp.bookapp.service.AuthorService;
import com.bookapp.bookapp.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/books")
public class BookController {

    @Autowired
    private BookService bookService;

    @Autowired
    private AuthorService authorService;

    // READ: List all books
    @GetMapping
    public String listBooks(Model model) {
        model.addAttribute("books", bookService.getAllBooks());
        return "books/list";
    }

    // READ: List books joined with author info (custom INNER JOIN query)
    @GetMapping("/joined")
    public String listBooksWithAuthors(Model model) {
        model.addAttribute("details", bookService.getBookAuthorDetails());
        return "books/joined-view";
    }

    // CREATE: Show form to add new book
    @GetMapping("/new")
    public String showAddForm(Model model) {
        model.addAttribute("book", new Book());
        model.addAttribute("authors", authorService.getAllAuthors());
        return "books/form";
    }

    // CREATE: Handle form submission to save new book
    @PostMapping("/save")
    public String saveBook(@ModelAttribute Book book, Model model) {
        try {
            bookService.saveBook(book);
            return "redirect:/books";
        } catch (RuntimeException e) {
            model.addAttribute("error", e.getMessage());
            model.addAttribute("authors", authorService.getAllAuthors());
            model.addAttribute("book", book);
            return "books/form";
        }
    }

    // UPDATE: Show edit form for existing book
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Book book = bookService.getBookById(id)
                .orElseThrow(() -> new RuntimeException("Book not found"));
        model.addAttribute("book", book);
        model.addAttribute("authors", authorService.getAllAuthors());
        return "books/edit";
    }

    // UPDATE: Handle form submission to update book
    @PostMapping("/update/{id}")
    public String updateBook(@PathVariable Long id, @ModelAttribute Book book, Model model) {
        try {
            bookService.updateBook(id, book);
            return "redirect:/books";
        } catch (RuntimeException e) {
            model.addAttribute("error", e.getMessage());
            model.addAttribute("authors", authorService.getAllAuthors());
            model.addAttribute("book", book);
            return "books/edit";
        }
    }
}