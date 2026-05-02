package com.example.app.services;

import com.example.app.entities.author;
import com.example.app.entities.book;
import com.example.app.repos.authorsrepo;
import com.example.app.repos.booksrepo;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class booksservice {

    private final booksrepo booksrepo;
    private final authorsrepo authorsrepo;

    public booksservice(booksrepo booksrepo, authorsrepo authorsrepo) {
        this.booksrepo = booksrepo;
        this.authorsrepo = authorsrepo;
    }

    public book create(book bookEntity) {
        Long authorId = bookEntity.getAuthor() != null ? bookEntity.getAuthor().getId() : null;
        if (authorId == null) {
            throw new IllegalArgumentException("Author id is required for book creation.");
        }

        author persistedAuthor = authorsrepo.findById(authorId)
                .orElseThrow(() -> new IllegalArgumentException("Author not found with id: " + authorId));

        bookEntity.setAuthor(persistedAuthor);
        return booksrepo.save(bookEntity);
    }

    @Transactional(readOnly = true)
    public List<book> findAll() {
        return booksrepo.findAll();
    }

    @Transactional(readOnly = true)
    public List<book> findAllWithAuthors() {
        return booksrepo.findAllBooksWithAuthors();
    }

    @Transactional(readOnly = true)
    public book findById(Long id) {
        return booksrepo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Book not found with id: " + id));
    }

    public book update(Long id, book updatedBook) {
        book existingBook = findById(id);
        existingBook.setTitle(updatedBook.getTitle());
        existingBook.setIsbn(updatedBook.getIsbn());
        existingBook.setPublishedYear(updatedBook.getPublishedYear());
        existingBook.setPrice(updatedBook.getPrice());

        if (updatedBook.getAuthor() != null && updatedBook.getAuthor().getId() != null) {
            Long authorId = updatedBook.getAuthor().getId();
            author persistedAuthor = authorsrepo.findById(authorId)
                    .orElseThrow(() -> new IllegalArgumentException("Author not found with id: " + authorId));
            existingBook.setAuthor(persistedAuthor);
        }

        return booksrepo.save(existingBook);
    }
}
