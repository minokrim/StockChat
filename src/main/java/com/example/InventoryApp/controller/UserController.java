package com.example.InventoryApp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.example.InventoryApp.dto.Request.CreateUserRequest;
import com.example.InventoryApp.entity.User;
import com.example.InventoryApp.repository.UserInterface;
import com.example.InventoryApp.service.UserService;

@Controller
public class UserController {

    @Autowired
    private final UserService userService;

    public UserController(UserService userService){
        this.userService=userService;
    }

    @PostMapping("/createNewUser")
    public ResponseEntity<User> CreateNewUser(@RequestBody CreateUserRequest request){
        User res=userService.createNewUser(request);

        return ResponseEntity.ok(res);
    }
}
