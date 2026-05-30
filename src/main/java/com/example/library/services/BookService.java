package com.example.library.services;

import com.example.library.models.dtos.requests.BookCreateDTO;
import com.example.library.models.dtos.requests.BookUpdateStockDTO;
import com.example.library.models.entities.Book;

public interface BookService {
    Book createBook(BookCreateDTO bookCreateDTO);
    Book updateBook(Long id, BookUpdateStockDTO bookUpdateStockDTO);
    Book getBookById(Long id);
}
