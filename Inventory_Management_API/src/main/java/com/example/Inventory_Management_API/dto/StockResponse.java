package com.example.Inventory_Management_API.dto;

import com.example.Inventory_Management_API.enums.TransactionType;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class StockResponse {

    private Long id;

    private Long productId;

    private String transactionType;

    private Integer quantity;

    private LocalDateTime createdAt;
}
