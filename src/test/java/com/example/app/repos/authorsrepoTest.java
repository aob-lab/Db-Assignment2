package com.example.app.repos;

import com.example.app.entities.author;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class authorsrepoTest {

    @Autowired
    private authorsrepo authorsrepo;

    @Test
    void testSaveAndFindAll() {
        author a1 = new author("Test Author", "test@example.com", "CA");
        authorsrepo.save(a1);

        List<author> all = authorsrepo.findAll();
        // Since we have a seeder, there might be 10 authors already + 1 we just added
        assertTrue(all.size() >= 1);
        author found = all.stream()
                .filter(a -> a.getEmail().equals("test@example.com"))
                .findFirst()
                .orElse(null);
        assertNotNull(found);
        assertEquals("Test Author", found.getFullName());
    }

    @Test
    void testFindByFullNameContaining() {
        author a1 = new author("SpecialName", "special@example.com", "CA");
        authorsrepo.save(a1);

        List<author> results = authorsrepo.findByFullNameContainingIgnoreCase("special");
        assertFalse(results.isEmpty());
        assertEquals("SpecialName", results.get(0).getFullName());
    }
}
