package com.example.bookstore.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "Books")
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class bookStore {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long bookid;
	
	@NotBlank(message = "Title is required")
	@Column(nullable = false, unique = true)
	private String title;
	
	@NotBlank(message = "Author is required")
	@Column(nullable = false)
	private String author;
	
	@Size(min = 13, max = 13, message = "ISBN must be 13 characters")
    @Pattern(regexp = "\\d{13}", message = "ISBN must be numeric")
    @Column(nullable = false, unique = true)
	private String isbn;
	
	@Column(nullable = false)
	private double price;
	
	@NotBlank(message = "Category is required")
	@Column(nullable = false)
	private String category;
	
	private int stock;
}

