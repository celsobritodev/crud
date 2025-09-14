package com.example.crud.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.crud.domain.product.ProductRepository;
import com.example.crud.domain.product.RequestProductDto;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/product")
public class ProductController {
	
	
	@Autowired
	private ProductRepository repository;
	
	@GetMapping
	public ResponseEntity<String> getAllProducts() {
		var allProducts = repository.findAll();
		return ResponseEntity.ok(allProducts.toString());
		
	}
	
	
	@PostMapping
	public ResponseEntity<String> registerProduct(@RequestBody @Valid RequestProductDto dataDto) {
		System.out.println(dataDto);
		// quando eu coloco só o .ok() eu tenho que colocar o .build() depois
		// quando eu coloco o .ok("alguma coisa") eu não preciso do .build()
		return ResponseEntity.ok().build();
		
	}
	
	
	

}
