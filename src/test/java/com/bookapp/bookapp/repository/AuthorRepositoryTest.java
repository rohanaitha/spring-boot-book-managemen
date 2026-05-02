package com.bookapp.bookapp.repository;

import com.bookapp.bookapp.entity.Author;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
@AutoConfigureTestDatabase
public class AuthorRepositoryTest {

    @Autowired
    private AuthorRepository authorRepository;

    @Test
    public void testSaveAuthor() {
        Author author = new Author("Test Author", "test@example.com", "India");
        Author saved = authorRepository.save(author);

        assertNotNull(saved.getId());
        assertEquals("Test Author", saved.getName());
        assertEquals("test@example.com", saved.getEmail());
    }

    @Test
    public void testFindAllAuthors() {
        Author author1 = new Author("Author One", "one@example.com", "USA");
        Author author2 = new Author("Author Two", "two@example.com", "UK");

        authorRepository.save(author1);
        authorRepository.save(author2);

        List<Author> authors = authorRepository.findAll();
        assertTrue(authors.size() >= 2);
    }

    @Test
    public void testFindByEmail() {
        Author author = new Author("Email Test", "uniqueemail@example.com", "Japan");
        authorRepository.save(author);

        Author found = authorRepository.findByEmail("uniqueemail@example.com");
        assertNotNull(found);
        assertEquals("Email Test", found.getName());
    }

    @Test
    public void testFindAuthorById() {
        Author author = new Author("FindById Test", "findbyid@example.com", "Germany");
        Author saved = authorRepository.save(author);

        Author found = authorRepository.findById(saved.getId()).orElse(null);
        assertNotNull(found);
        assertEquals("FindById Test", found.getName());
    }
}