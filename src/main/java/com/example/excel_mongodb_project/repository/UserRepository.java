package com.example.excel_mongodb_project.repository;

import java.util.Set;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.example.excel_mongodb_project.model.User;

public interface UserRepository extends MongoRepository<User, String> {
    
    // Used to check for duplicate emails efficiently 
    boolean existsByEmail(String email);
    
    // Check multiple emails in one query
    Set<User> findByEmailIn(Set<String> emails);
}