package com.example.InventoryApp.dto.Request;

public class CreateUserRequest {
    private String user_name;
    private String user_email;
    private String mobile_number;
    private String user_business_name;
    private String user_businessType;
    public String getUser_name() {
        return user_name;
    }
    public void setUser_name(String user_name) {
        this.user_name = user_name;
    }
    public String getUser_email() {
        return user_email;
    }
    public void setUser_email(String user_email) {
        this.user_email = user_email;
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
