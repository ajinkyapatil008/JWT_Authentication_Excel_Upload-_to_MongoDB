package com.example.excel_mongodb_project.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.Data;

@Data
@Document(collection = "users")
public class User {
    @Id
    private String id;
    private String name;
    
    // Ensure email is indexed for faster duplicate checks 
    @Indexed(unique = true)
    private String email; 
    
    private Integer age;
}