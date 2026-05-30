package com.example.library.controllers;

import com.example.library.models.dtos.requests.BookCreateDTO;
import com.example.library.models.dtos.requests.BookUpdateStockDTO;
import com.example.library.models.entities.Book;
import com.example.library.services.BookService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/books")
@RequiredArgsConstructor
public class BookController {

    private final BookService bookService;

    @PostMapping
    public Book createBook(@ModelAttribute BookCreateDTO bookCreateDTO) {
        return bookService.createBook(bookCreateDTO);
    }

    @PatchMapping("/update/{id}")
    public Book updateBook(@PathVariable Long id, @Valid @RequestBody BookUpdateStockDTO bookUpdateStockDTO) {
        return bookService.updateBook(id, bookUpdateStockDTO);
    }

    @GetMapping("/{id}")
    public Book getBookById(@PathVariable Long id) {
        return bookService.getBookById(id);
    }
}
