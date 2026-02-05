package com.example.InventoryApp.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table
public class Stock {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private int userId;
    private String stockName;
    private int quantity;
    private Boolean status;
    private String description;
    private int price;

    

    public Stock(Long id, int userId, String stockName, int quantity, Boolean status, String description, int price) {
        this.id = id;
        this.userId = userId;
        this.stockName = stockName;
        this.quantity = quantity;
        this.status = status;
        this.description = description;
        this.price = price;
    }

    public Stock() {
    }

    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public int getUserId() {
        return userId;
    }
    public void setUserId(int userId) {
        this.userId = userId;
    }
    public String getStockName() {
        return stockName;
    }
    public void setStockName(String stockName) {
        this.stockName = stockName;
    }
    public int getQuantity() {
        return quantity;
    }
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
    public Boolean getStatus() {
        return status;
    }
    public void setStatus(Boolean status) {
        this.status = status;
    }
    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }
    public int isPrice() {
        return price;
    }
    public void setPrice(int price) {
        this.price = price;
    }

    
}
