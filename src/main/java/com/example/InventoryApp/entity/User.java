package com.example.InventoryApp.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="UsersTable")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name= "id", nullable = false, updatable = false)
    private Long id;
    private String user_name;
    private String userEmail;
    private String mobile_number;
    private String user_business_name;
    private String user_businessType;

    
    public User() {
    }

    

    public User(String user_name, String user_email, String mobile_number, String user_business_name,String user_businessType) {
        this.user_name = user_name;
        this.userEmail = user_email;
        this.mobile_number = mobile_number;
        this.user_business_name = user_business_name;
        this.user_businessType = user_businessType;
    }



    public String getUser_name() {
        return user_name;
    }
    public void setUser_name(String user_name) {
        this.user_name = user_name;
    }
    public String getUser_email() {
        return userEmail;
    }
    public void setUser_email(String user_email) {
        this.userEmail = user_email;
    }
    public String getMobile_number() {
        return mobile_number;
    }
    public void setMobile_number(String mobile_number) {
        this.mobile_number = mobile_number;
    }
    public String getUser_business_name() {
        return user_business_name;
    }
    public void setUser_business_name(String user_business_name) {
        this.user_business_name = user_business_name;
    }
    public String getUser_businessType() {
        return user_businessType;
    }
    public void setUser_businessType(String user_businessType) {
        this.user_businessType = user_businessType;
    }

    
}
