package com.example.bookstore.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.bookstore.models.bookStore;

public interface bookstoreservice {
    
	String insert(bookStore book);
	String delete(Long id);
	List<bookStore> getAll();
	Optional<bookStore> getById(Long id);
	String updation(bookStore book);
}
