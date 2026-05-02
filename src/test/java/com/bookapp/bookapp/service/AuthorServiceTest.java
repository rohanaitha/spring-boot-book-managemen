package com.bookapp.bookapp.service;

import com.bookapp.bookapp.entity.Author;
import com.bookapp.bookapp.repository.AuthorRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class AuthorServiceTest {

    @Mock
    private AuthorRepository authorRepository;

    @InjectMocks
    private AuthorService authorService;

    private Author author;

    @BeforeEach
    public void setUp() {
        author = new Author("J.K. Rowling", "jk@example.com", "UK");
        author.setId(1L);
    }

    @Test
    public void testGetAllAuthors() {
        Author author2 = new Author("Stephen King", "sk@example.com", "USA");
        when(authorRepository.findAll()).thenReturn(Arrays.asList(author, author2));

        List<Author> authors = authorService.getAllAuthors();

        assertEquals(2, authors.size());
        verify(authorRepository, times(1)).findAll();
    }

    @Test
    public void testGetAuthorById() {
        when(authorRepository.findById(1L)).thenReturn(Optional.of(author));

        Optional<Author> result = authorService.getAuthorById(1L);

        assertTrue(result.isPresent());
        assertEquals("J.K. Rowling", result.get().getName());
        verify(authorRepository, times(1)).findById(1L);
    }

    @Test
    public void testSaveAuthor() {
        when(authorRepository.save(any(Author.class))).thenReturn(author);

        Author saved = authorService.saveAuthor(author);

        assertNotNull(saved);
        assertEquals("J.K. Rowling", saved.getName());
        verify(authorRepository, times(1)).save(author);
    }

    @Test
    public void testUpdateAuthor() {
        Author updatedDetails = new Author("J.K. Rowling Updated", "jk_new@example.com", "Scotland");
        when(authorRepository.findById(1L)).thenReturn(Optional.of(author));
        when(authorRepository.save(any(Author.class))).thenReturn(author);

        Author updated = authorService.updateAuthor(1L, updatedDetails);

        assertEquals("J.K. Rowling Updated", updated.getName());
        assertEquals("jk_new@example.com", updated.getEmail());
        verify(authorRepository, times(1)).findById(1L);
        verify(authorRepository, times(1)).save(any(Author.class));
    }

    @Test
    public void testUpdateAuthor_NotFound() {
        when(authorRepository.findById(99L)).thenReturn(Optional.empty());

        Exception exception = assertThrows(RuntimeException.class, () -> {
            authorService.updateAuthor(99L, author);
        });

        assertTrue(exception.getMessage().contains("Author not found"));
    }
}