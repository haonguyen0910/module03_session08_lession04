package com.example.library.services.impl;

import com.example.library.exceptions.ResourceNotFoundException;
import com.example.library.models.dtos.requests.BookCreateDTO;
import com.example.library.models.dtos.requests.BookUpdateStockDTO;
import com.example.library.models.entities.Book;
import com.example.library.repositories.BookRepository;
import com.example.library.services.BookService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;

    private static final String UPLOAD_DIR = "uploads/";

    @Override
    public Book createBook(BookCreateDTO bookCreateDTO) {

        String fileName = null;

        MultipartFile file = bookCreateDTO.getCoverImage();

        if (file != null && !file.isEmpty()) {

            try {
                Path uploadPath = Paths.get(UPLOAD_DIR);
                if (!Files.exists(uploadPath)) {
                    Files.createDirectories(uploadPath);
                }

                String originalName = file.getOriginalFilename();
                fileName = UUID.randomUUID() + "_" + originalName;
                Path filePath = uploadPath.resolve(fileName);
                Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);
            } catch (IOException e) {
                throw new RuntimeException("Upload ảnh thất bại");
            }
        }

        Book book = Book.builder()
                .title(bookCreateDTO.getTitle())
                .author(bookCreateDTO.getAuthor())
                .stock(bookCreateDTO.getStock())
                .coverUrl(fileName)
                .build();

        return bookRepository.save(book);
    }

    @Override
    public Book updateBook(Long id, BookUpdateStockDTO bookUpdateStockDTO) {
        Book book = bookRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Id: " + id + " không tìm thấy"));

        book.setStock(bookUpdateStockDTO.getStock());

        return bookRepository.save(book);
    }

    @Override
    public Book getBookById(Long id) {
        return bookRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Id: " + id + " không tìm thấy"));
    }
}
