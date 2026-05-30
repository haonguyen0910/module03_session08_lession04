package com.example.library.services;

import com.example.library.models.dtos.requests.BorrowCreateDTO;
import com.example.library.models.entities.Borrow;

public interface BorrowService {
    Borrow createBorrow(BorrowCreateDTO borrowCreateDTO);
}
