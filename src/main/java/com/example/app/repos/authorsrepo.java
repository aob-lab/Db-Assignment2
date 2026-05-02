package com.example.app.repos;

import com.example.app.entities.author;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface authorsrepo extends JpaRepository<author, Long> {

    List<author> findByFullNameContainingIgnoreCase(String fullName);

    @Query("SELECT DISTINCT a FROM author a LEFT JOIN FETCH a.books")
    List<author> findAuthorsWithBooks();

    @Query("SELECT a FROM author a INNER JOIN a.books b")
    List<author> findAuthorsOnlyWithBooks();
}
