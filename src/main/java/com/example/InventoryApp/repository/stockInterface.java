package com.example.InventoryApp.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.InventoryApp.entity.Stock;

public interface stockInterface extends JpaRepository<Stock,Long>{
    boolean existsByStockName(String stockName);
}
