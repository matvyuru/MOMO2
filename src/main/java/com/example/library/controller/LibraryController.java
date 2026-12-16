package com.example.library.controller;

import com.example.library.entity.Author;
import com.example.library.entity.Book;
import com.example.library.service.LibraryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class LibraryController {

    @Autowired
    private LibraryService libraryService;

    @GetMapping("/")
    public String index() {
        return "index";
    }

    // --- Authors ---
    @GetMapping("/authors")
    public String authors(Model model) {
        model.addAttribute("authors", libraryService.getAllAuthors());
        return "authors";
    }

    @GetMapping("/authors/new")
    public String newAuthor(Model model) {
        model.addAttribute("author", new Author());
        return "author-form";
    }

    @PostMapping("/authors/save")
    public String saveAuthor(@ModelAttribute Author author) {
        libraryService.saveAuthor(author);
        return "redirect:/authors";
    }

    @GetMapping("/authors/edit/{id}")
    public String editAuthor(@PathVariable Integer id, Model model) {
        model.addAttribute("author", libraryService.findAuthor(id));
        return "author-form";
    }

    @GetMapping("/authors/delete/{id}")
    public String deleteAuthor(@PathVariable Integer id) {
        libraryService.deleteAuthor(id);
        return "redirect:/authors";
    }

    // --- Books ---
    @GetMapping("/books")
    public String books(Model model) {
        model.addAttribute("books", libraryService.getAllBooks());
        return "books";
    }

    @GetMapping("/books/new")
    public String newBook(Model model) {
        model.addAttribute("book", new Book());
        model.addAttribute("authors", libraryService.getAllAuthors());
        return "book-form";
    }

    @PostMapping("/books/save")
    public String saveBook(@ModelAttribute Book book, @RequestParam Integer authorId) {
        Author author = libraryService.findAuthor(authorId);
        book.setAuthor(author);
        libraryService.saveBook(book);
        return "redirect:/books";
    }

    @GetMapping("/books/edit/{id}")
    public String editBook(@PathVariable Integer id, Model model) {
        model.addAttribute("book", libraryService.findBook(id));
        model.addAttribute("authors", libraryService.getAllAuthors());
        return "book-form";
    }

    @GetMapping("/books/delete/{id}")
    public String deleteBook(@PathVariable Integer id) {
        libraryService.deleteBook(id);
        return "redirect:/books";
    }
}