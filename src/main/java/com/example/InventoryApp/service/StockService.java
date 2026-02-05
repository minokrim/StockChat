package com.example.InventoryApp.service;

import org.springframework.stereotype.Service;

import com.example.InventoryApp.dto.Request.CreatenewItem;
import com.example.InventoryApp.entity.Stock;
import com.example.InventoryApp.repository.stockInterface;

@Service
public class StockService {
    
    private final stockInterface stockRepo;

    public StockService(stockInterface stockRepo) {
        this.stockRepo = stockRepo;
    }

    public Stock AddnewItemToInventory(CreatenewItem newItem){
        if(stockRepo.existsByStockName(newItem.getStockName())){
            throw new IllegalStateException("Item already exist in inventory");
        }
        Stock setStock=new Stock();

        setStock.setId(newItem.getId());
        setStock.setPrice(newItem.getPrice());
        setStock.setQuantity(newItem.getQuantity());
        setStock.setStockName(newItem.getStockName());
        setStock.setUserId(newItem.getUserId());
        setStock.setStatus(newItem.getStatus());

        return stockRepo.save(setStock);
    }
}
