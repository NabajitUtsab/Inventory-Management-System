package com.example.Inventory_Management_API.repository;


import com.example.Inventory_Management_API.entity.StockTransaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TransactionRepo extends JpaRepository<StockTransaction, Long> {

    List<StockTransaction> findByProductId(Long productid);
}
