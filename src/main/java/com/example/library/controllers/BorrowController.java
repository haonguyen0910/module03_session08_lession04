package com.example.library.controllers;

import com.example.library.models.dtos.requests.BorrowCreateDTO;
import com.example.library.models.entities.Borrow;
import com.example.library.services.BorrowService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/borrows")
@RequiredArgsConstructor
public class BorrowController {

    private final BorrowService borrowService;

    @PostMapping
    public Borrow createBorrow(@Valid @RequestBody BorrowCreateDTO borrowCreateDTO) {
        return borrowService.createBorrow(borrowCreateDTO);
    }
}