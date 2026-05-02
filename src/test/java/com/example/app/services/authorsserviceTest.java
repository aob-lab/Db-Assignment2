package com.example.app.services;

import com.example.app.entities.author;
import com.example.app.repos.authorsrepo;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class authorsserviceTest {

    @Mock
    private authorsrepo authorsrepo;

    @InjectMocks
    private authorsservice authorsservice;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testFindAll() {
        author a1 = new author("Author 1", "a1@example.com", "US");
        author a2 = new author("Author 2", "a2@example.com", "UK");
        when(authorsrepo.findAll()).thenReturn(Arrays.asList(a1, a2));

        List<author> result = authorsservice.findAll();
        assertEquals(2, result.size());
        verify(authorsrepo, times(1)).findAll();
    }

    @Test
    void testFindById() {
        author a1 = new author("Author 1", "a1@example.com", "US");
        a1.setId(1L);
        when(authorsrepo.findById(1L)).thenReturn(Optional.of(a1));

        author result = authorsservice.findById(1L);
        assertNotNull(result);
        assertEquals("Author 1", result.getFullName());
    }

    @Test
    void testCreate() {
        author a1 = new author("New Author", "new@example.com", "FR");
        when(authorsrepo.save(any(author.class))).thenReturn(a1);

        author result = authorsservice.create(a1);
        assertEquals("New Author", result.getFullName());
        verify(authorsrepo, times(1)).save(a1);
    }
}
