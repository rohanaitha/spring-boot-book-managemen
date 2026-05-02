package com.bookapp.bookapp.service;

import com.bookapp.bookapp.entity.Author;
import com.bookapp.bookapp.repository.AuthorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AuthorService {

    @Autowired
    private AuthorRepository authorRepository;

    // READ: Get all authors
    public List<Author> getAllAuthors() {
        return authorRepository.findAll();
    }

    // READ: Get a single author by ID
    public Optional<Author> getAuthorById(Long id) {
        return authorRepository.findById(id);
    }

    // CREATE: Save a new author with exception handling
    public Author saveAuthor(Author author) {
        try {
            return authorRepository.save(author);
        } catch (DataIntegrityViolationException e) {
            throw new RuntimeException("Email already exists or data integrity violation: " + e.getMessage());
        }
    }

    // UPDATE: Update an existing author
    public Author updateAuthor(Long id, Author authorDetails) {
        Author author = authorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Author not found with id: " + id));
        author.setName(authorDetails.getName());
        author.setEmail(authorDetails.getEmail());
        author.setCountry(authorDetails.getCountry());
        try {
            return authorRepository.save(author);
        } catch (DataIntegrityViolationException e) {
            throw new RuntimeException("Update failed - integrity violation: " + e.getMessage());
        }
    }
}