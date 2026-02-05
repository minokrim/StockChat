package com.example.InventoryApp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.InventoryApp.dto.Request.CreateUserRequest;
import com.example.InventoryApp.entity.User;
import com.example.InventoryApp.repository.UserInterface;

@Service
public class UserService {

    private final UserInterface userRepository;

    public UserService(UserInterface userRepository){
        this.userRepository=userRepository;
    }

    public User createNewUser(CreateUserRequest createUser){
        if(userRepository.existsByUserEmail(createUser.getUser_email())){
            throw new IllegalStateException("user already exists");
        }
        User setUser = new User();

        setUser.setUser_name(createUser.getUser_name());
        setUser.setMobile_number(createUser.getMobile_number());
        setUser.setUser_email(createUser.getUser_email());
        setUser.setUser_business_name(createUser.getUser_business_name());
        setUser.setUser_businessType(createUser.getUser_businessType());

         return userRepository.save(setUser);
        
    }
}
