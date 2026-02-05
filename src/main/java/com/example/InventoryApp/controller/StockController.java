package com.example.InventoryApp.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;

import com.example.InventoryApp.dto.Request.CreatenewItem;
import com.example.InventoryApp.entity.Stock;
import com.example.InventoryApp.repository.stockInterface;
import com.example.InventoryApp.service.StockService;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class StockController {

    private final StockService stockService;

    public StockController(StockService stockService) {
        this.stockService=stockService;
    }

    @PostMapping("/addNewItem")
    public ResponseEntity<Stock> addNewItem(@RequestBody CreatenewItem newItem) {

        Stock res=stockService.AddnewItemToInventory(newItem);

        return ResponseEntity.ok(res);
    }
    


}
