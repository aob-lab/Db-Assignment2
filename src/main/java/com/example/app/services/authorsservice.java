package com.example.app.services;

import com.example.app.entities.author;
import com.example.app.repos.authorsrepo;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class authorsservice {

    private final authorsrepo authorsrepo;

    public authorsservice(authorsrepo authorsrepo) {
        this.authorsrepo = authorsrepo;
    }

    public author create(author authorEntity) {
        return authorsrepo.save(authorEntity);
    }

    @Transactional(readOnly = true)
    public List<author> findAll() {
        return authorsrepo.findAll();
    }

    @Transactional(readOnly = true)
    public List<author> findAllWithBooks() {
        return authorsrepo.findAuthorsOnlyWithBooks();
    }

    @Transactional(readOnly = true)
    public author findById(Long id) {
        return authorsrepo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Author not found with id: " + id));
    }

    public author update(Long id, author updatedAuthor) {
        author existingAuthor = findById(id);
        existingAuthor.setFullName(updatedAuthor.getFullName());
        existingAuthor.setEmail(updatedAuthor.getEmail());
        existingAuthor.setNationality(updatedAuthor.getNationality());
        return authorsrepo.save(existingAuthor);
    }
}
