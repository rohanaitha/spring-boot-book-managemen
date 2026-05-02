package com.bookapp.bookapp.repository;

import com.bookapp.bookapp.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {

    // Custom query with INNER JOIN - returns Book objects with author info
    @Query("SELECT b FROM Book b INNER JOIN b.author a")
    List<Book> findAllBooksWithAuthors();

    // Custom query - returns combined data (book title, genre, price, author name, country)
    @Query("SELECT b.title, b.genre, b.price, a.name, a.country " +
           "FROM Book b INNER JOIN b.author a")
    List<Object[]> findBookAuthorDetails();
}