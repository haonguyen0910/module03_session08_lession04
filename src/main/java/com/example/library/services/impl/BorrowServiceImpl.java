package com.example.library.services.impl;

import com.example.library.models.dtos.requests.BorrowCreateDTO;
import com.example.library.models.entities.Borrow;
import com.example.library.repositories.BorrowRepository;
import com.example.library.services.BorrowService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class BorrowServiceImpl implements BorrowService {

    private final BorrowRepository borrowRepository;
    @Override
    public Borrow createBorrow(BorrowCreateDTO borrowCreateDTO) {
        Borrow borrow = Borrow.builder()
                .username(borrowCreateDTO.getUsername())
                .bookId(borrowCreateDTO.getBookId())
                .build();

        return borrowRepository.save(borrow);
    }
}
