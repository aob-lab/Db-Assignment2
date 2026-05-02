package com.example.app.controllers;

import com.example.app.entities.author;
import com.example.app.entities.book;
import com.example.app.services.authorsservice;
import com.example.app.services.booksservice;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping
public class controller {

    private final authorsservice authorsservice;
    private final booksservice booksservice;

    public controller(authorsservice authorsservice, booksservice booksservice) {
        this.authorsservice = authorsservice;
        this.booksservice = booksservice;
    }

    @GetMapping("/")
    public String home() {
        return "home";
    }

    @GetMapping("/authors")
    public String listAuthors(Model model) {
        model.addAttribute("authors", authorsservice.findAllWithBooks());
        return "authorlist";
    }

    @GetMapping("/authors/new")
    public String newAuthorForm(Model model) {
        model.addAttribute("author", new author());
        model.addAttribute("formAction", "/authors");
        model.addAttribute("formTitle", "Add Author");
        return "authorform";
    }

    @PostMapping("/authors")
    public String createAuthor(@ModelAttribute("author") author authorEntity, RedirectAttributes redirectAttributes) {
        try {
            authorsservice.create(authorEntity);
            redirectAttributes.addFlashAttribute("successMessage", "Author added successfully.");
            return "redirect:/authors";
        } catch (DataIntegrityViolationException ex) {
            redirectAttributes.addFlashAttribute("errorMessage", "Author could not be saved. Check unique fields like email.");
            return "redirect:/authors/new";
        }
    }

    @GetMapping("/authors/edit/{id}")
    public String editAuthorForm(@PathVariable Long id, Model model) {
        model.addAttribute("author", authorsservice.findById(id));
        model.addAttribute("formAction", "/authors/update/" + id);
        model.addAttribute("formTitle", "Update Author");
        return "authorform";
    }

    @PostMapping("/authors/update/{id}")
    public String updateAuthor(@PathVariable Long id, @ModelAttribute("author") author authorEntity,
                               RedirectAttributes redirectAttributes) {
        try {
            authorsservice.update(id, authorEntity);
            redirectAttributes.addFlashAttribute("successMessage", "Author updated successfully.");
        } catch (DataIntegrityViolationException ex) {
            redirectAttributes.addFlashAttribute("errorMessage", "Update failed due to data integrity constraints.");
            return "redirect:/authors/edit/" + id;
        }
        return "redirect:/authors";
    }

    @GetMapping("/books")
    public String listBooks(Model model) {
        model.addAttribute("books", booksservice.findAllWithAuthors());
        return "bookslist";
    }

    @GetMapping("/books/new")
    public String newBookForm(Model model) {
        model.addAttribute("book", new book());
        model.addAttribute("authors", authorsservice.findAll());
        model.addAttribute("formAction", "/books");
        model.addAttribute("formTitle", "Add Book");
        return "bookform";
    }

    @PostMapping("/books")
    public String createBook(@ModelAttribute("book") book bookEntity, @RequestParam("authorId") Long authorId,
                             RedirectAttributes redirectAttributes) {
        try {
            author refAuthor = new author();
            refAuthor.setId(authorId);
            bookEntity.setAuthor(refAuthor);
            booksservice.create(bookEntity);
            redirectAttributes.addFlashAttribute("successMessage", "Book added successfully.");
            return "redirect:/books";
        } catch (DataIntegrityViolationException ex) {
            redirectAttributes.addFlashAttribute("errorMessage", "Book could not be saved. Check unique fields like ISBN.");
            return "redirect:/books/new";
        }
    }

    @GetMapping("/books/edit/{id}")
    public String editBookForm(@PathVariable Long id, Model model) {
        book existingBook = booksservice.findById(id);
        model.addAttribute("book", existingBook);
        model.addAttribute("authors", authorsservice.findAll());
        model.addAttribute("formAction", "/books/update/" + id);
        model.addAttribute("formTitle", "Update Book");
        return "bookform";
    }

    @PostMapping("/books/update/{id}")
    public String updateBook(@PathVariable Long id, @ModelAttribute("book") book bookEntity,
                             @RequestParam("authorId") Long authorId, RedirectAttributes redirectAttributes) {
        try {
            author refAuthor = new author();
            refAuthor.setId(authorId);
            bookEntity.setAuthor(refAuthor);
            booksservice.update(id, bookEntity);
            redirectAttributes.addFlashAttribute("successMessage", "Book updated successfully.");
            return "redirect:/books";
        } catch (DataIntegrityViolationException ex) {
            redirectAttributes.addFlashAttribute("errorMessage", "Book update failed due to data integrity constraints.");
            return "redirect:/books/edit/" + id;
        }
    }

    @ModelAttribute("navCounts")
    public String navCounts() {
        List<author> allAuthors = authorsservice.findAll();
        List<book> allBooks = booksservice.findAll();
        return "Authors: " + allAuthors.size() + " | Books: " + allBooks.size();
    }
}
