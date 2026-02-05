package com.example.InventoryApp.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.InventoryApp.entity.User;

public interface UserInterface extends JpaRepository<User,Long> {
    boolean existsByUserEmail(String userEmail);
}
