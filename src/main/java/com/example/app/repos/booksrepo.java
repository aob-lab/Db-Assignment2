package com.example.app.repos;

import com.example.app.entities.book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface booksrepo extends JpaRepository<book, Long> {

    List<book> findByTitleContainingIgnoreCase(String title);

    @Query("SELECT b FROM book b INNER JOIN b.author a")
    List<book> findAllBooksWithAuthors();
}
