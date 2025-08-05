package com.example.bookstore.service.imple;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.bookstore.models.bookStore;
import com.example.bookstore.repo.bookstorerepo;
import com.example.bookstore.service.bookstoreservice;

@Service
public class bookstoreserviceimple implements bookstoreservice {

	@Autowired
	bookstorerepo repo;
	
	@Override
	public String insert(bookStore book) {
		repo.save(book);
		return "Book successfully added";
	}

	@Override
	public String delete(Long id) {
		repo.deleteById(id);
		return "Book successfully deleted";
	}

	@Override
	public List<bookStore> getAll() {
		return (List<bookStore>) repo.findAll();
	}

	@Override
	public Optional<bookStore> getById(Long id) {
		return repo.findById(id);
	}

	@Override
	public String updation(bookStore book) {
		long id = book.getBookid();
		bookStore bs = repo.findById(id).get();
		bs.setTitle(book.getTitle());
		bs.setAuthor(book.getAuthor());
		bs.setIsbn(book.getIsbn());
		bs.setPrice(book.getPrice());
		bs.setCategory(book.getCategory());
		bs.setStock(book.getStock());
		repo.save(book);
		return "Successfully Updated";
	}

}
