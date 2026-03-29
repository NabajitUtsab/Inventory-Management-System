package com.example.Inventory_Management_API.service;

import com.example.Inventory_Management_API.dto.ProductRequest;
import com.example.Inventory_Management_API.dto.ProductResponse;
import com.example.Inventory_Management_API.dto.StockRequest;
import com.example.Inventory_Management_API.dto.StockResponse;
import com.example.Inventory_Management_API.entity.Product;
import com.example.Inventory_Management_API.entity.StockTransaction;
import com.example.Inventory_Management_API.enums.TransactionType;
import com.example.Inventory_Management_API.exception.ResourceNotFoundException;
import com.example.Inventory_Management_API.repository.ProductRepo;
import com.example.Inventory_Management_API.repository.TransactionRepo;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepo productRepo;

    private final TransactionRepo transactionRepo;

    public ProductResponse createProduct(ProductRequest productRequest) {
        Product product = Product.builder()
                .name(productRequest.getName())
                .description(productRequest.getDescription())
                .price(productRequest.getPrice())
                .currentStock(0)
                .build();

        productRepo.save(product);

        return ProductResponse.builder()
                .id(product.getId())
                .name(product.getName())
                .description(product.getDescription())
                .price(product.getPrice())
                .currentStock(0)
                .build();
    }


    public ProductResponse getProductById(Long productId) {

        Product product = productRepo.findById(productId).orElseThrow(() -> new ResourceNotFoundException());

        return ProductResponse.builder()
                .id(product.getId())
                .name(product.getName())
                .description(product.getDescription())
                .price(product.getPrice())
                .currentStock(product.getCurrentStock())
                .build();
    }


    public List<ProductResponse> getAllProducts() {
        List<Product> products = productRepo.findAll();

        List<ProductResponse> productResponses = products.stream().map(
                product -> ProductResponse.builder()
                        .id(product.getId())
                        .name(product.getName())
                        .description(product.getDescription())
                        .price(product.getPrice())
                        .currentStock(product.getCurrentStock())
                        .build()
        ).toList();

        return productResponses;
    }


    @Transactional
    public void stockAdd(StockRequest stockRequest, Long productId) {

        if (stockRequest.getQuantity() <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than 0 ");
        }

        Product product = productRepo.findById(productId).orElseThrow(() -> new ResourceNotFoundException());

        product.setCurrentStock(product.getCurrentStock() + stockRequest.getQuantity());
        productRepo.save(product);


        StockTransaction stockTransaction = StockTransaction.builder()
                .productId(product.getId())
                .transactionType(TransactionType.IN)
                .quantity(stockRequest.getQuantity())
                .build();

        transactionRepo.save(stockTransaction);
    }


    @Transactional
    public void stockRemove(StockRequest stockRequest, Long productId) {
        if (stockRequest.getQuantity() <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than 0 ");
        }

        Product product = productRepo.findById(productId).orElseThrow(() -> new ResourceNotFoundException());

        if (stockRequest.getQuantity() > product.getCurrentStock()) {
            throw new IllegalStateException("Insufficient stock");
        }

        product.setCurrentStock(product.getCurrentStock() - stockRequest.getQuantity());
        productRepo.save(product);


        StockTransaction stockTransaction = StockTransaction.builder()
                .productId(product.getId())
                .transactionType(TransactionType.OUT)
                .quantity(stockRequest.getQuantity())
                .build();

        transactionRepo.save(stockTransaction);
    }


    public Integer getStock(Long productId) {

        Product product = productRepo.findById(productId).orElseThrow(() -> new ResourceNotFoundException());

        return product.getCurrentStock();
    }


    public List<StockResponse> getTransactionsList(Long productId) {

        Product product = productRepo.findById(productId).orElseThrow(() -> new ResourceNotFoundException());
        List<StockTransaction> stockTransactions = transactionRepo.findByProductId(productId);

        List<StockResponse> stockResponses = stockTransactions.stream().map(
                response-> StockResponse.builder()
                        .id(response.getId())
                        .productId(response.getProductId())
                        .transactionType(response.getTransactionType().name())
                        .quantity(response.getQuantity())
                        .createdAt(response.getCreatedAt())
                        .build()
        ).toList();

        return stockResponses;
    }
}
