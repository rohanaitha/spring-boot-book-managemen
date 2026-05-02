package com.bookapp.bookapp.service;

import com.bookapp.bookapp.entity.Book;
import com.bookapp.bookapp.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BookService {

    @Autowired
    private BookRepository bookRepository;

    // READ: Get all books
    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    // READ: Get all books with their authors (using inner join)
    public List<Book> getAllBooksWithAuthors() {
        return bookRepository.findAllBooksWithAuthors();
    }

    // READ: Get combined book + author details (using inner join)
    public List<Object[]> getBookAuthorDetails() {
        return bookRepository.findBookAuthorDetails();
    }

    // READ: Get a single book by ID
    public Optional<Book> getBookById(Long id) {
        return bookRepository.findById(id);
    }

    // CREATE: Save a new book with exception handling
    public Book saveBook(Book book) {
        try {
            return bookRepository.save(book);
        } catch (DataIntegrityViolationException e) {
            throw new RuntimeException("Data integrity violation: " + e.getMessage());
        }
    }

    // UPDATE: Update an existing book
    public Book updateBook(Long id, Book bookDetails) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Book not found with id: " + id));
        book.setTitle(bookDetails.getTitle());
        book.setGenre(bookDetails.getGenre());
        book.setPrice(bookDetails.getPrice());
        book.setPublishedYear(bookDetails.getPublishedYear());
        book.setAuthor(bookDetails.getAuthor());
        try {
            return bookRepository.save(book);
        } catch (DataIntegrityViolationException e) {
            throw new RuntimeException("Update failed - integrity violation: " + e.getMessage());
        }
    }
}