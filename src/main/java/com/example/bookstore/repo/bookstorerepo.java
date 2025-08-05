package com.example.bookstore.repo;

import org.springframework.data.repository.CrudRepository;

import com.example.bookstore.models.bookStore;

public interface bookstorerepo extends CrudRepository<bookStore, Long>{

}
