package com.example.Inventory_Management_API.controller;

import com.example.Inventory_Management_API.dto.ProductRequest;
import com.example.Inventory_Management_API.dto.ProductResponse;
import com.example.Inventory_Management_API.dto.StockRequest;
import com.example.Inventory_Management_API.dto.StockResponse;
import com.example.Inventory_Management_API.entity.StockTransaction;
import com.example.Inventory_Management_API.service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @PostMapping
    public ResponseEntity<?> addProduct(@Valid @RequestBody ProductRequest productRequest) {
        ProductResponse productResponse = productService.createProduct(productRequest);

        return ResponseEntity.ok(productResponse);
    }


    @GetMapping("/{productId}")
    public ResponseEntity<?> getProductById(@PathVariable Long productId) {
        ProductResponse productResponse = productService.getProductById(productId);
        return ResponseEntity.ok(productResponse);
    }


    @GetMapping
    public ResponseEntity<?> getAllProducts() {
        List<ProductResponse> productResponseList = productService.getAllProducts();

        return ResponseEntity.ok(productResponseList);
    }


    @PostMapping("/{productId}/stock-in")
    public ResponseEntity<?> stockIn(@Valid @RequestBody StockRequest stockRequest, @PathVariable Long productId) {
        productService.stockAdd(stockRequest, productId);

        return ResponseEntity.ok("Stock added successfully");
    }


    @PostMapping("/{productId}/stock-out")
    public ResponseEntity<?> stockOut(@Valid @RequestBody StockRequest stockRequest, @PathVariable Long productId) {
        productService.stockRemove(stockRequest, productId);

        return ResponseEntity.ok("Stock removed successfully");
    }


    @GetMapping("/{productId}/stock")
    public ResponseEntity<?> getStock(@PathVariable Long productId) {
        Integer current_stock = productService.getStock(productId);

        String message = "Current Stock of product " + productId + " is: " + current_stock;

        return new ResponseEntity<>(message, HttpStatus.OK);
    }


    @GetMapping("/{productId}/transactions")
    public List<StockResponse> getTransactionHistory(@PathVariable Long productId) {

        List<StockResponse> stockTransactionsList = productService.getTransactionsList(productId);

        return stockTransactionsList;
    }


}
