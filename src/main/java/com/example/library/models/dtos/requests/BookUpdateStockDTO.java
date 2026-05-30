package com.example.library.models.dtos.requests;

import jakarta.validation.constraints.Min;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BookUpdateStockDTO {

    @Min(value = 0, message = "Stock must be a non-negative integer.")
    private Integer stock;
}