package com.example.bookstore.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.bookstore.models.bookStore;
import com.example.bookstore.service.bookstoreservice;

@RestController
@RequestMapping("/api/v1/books")
public class bookstorecontroller {

	@Autowired
	bookstoreservice bookserv;
	
	@PostMapping("/insert")
	public String insert(@RequestBody bookStore book) {
		return bookserv.insert(book);
	}
	
	@DeleteMapping("/delete/{id}")
	public String delete(@PathVariable long id) {
		return  bookserv.delete(id);
	}
	
	@GetMapping("/getAll")
	public List<bookStore> getAll(){
		return bookserv.getAll();
	}
	
	@GetMapping("/getById/{id}")
	public Optional<bookStore> getById(@PathVariable long id){
		return bookserv.getById(id);
	}
	
	@PutMapping("/update")
	public String updation(@RequestBody bookStore book) {
		return bookserv.updation(book);
	}
}
