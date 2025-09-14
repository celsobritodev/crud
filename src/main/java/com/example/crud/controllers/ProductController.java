package com.example.crud.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.crud.domain.product.Product;
import com.example.crud.domain.product.ProductRepository;
import com.example.crud.domain.product.RequestProductDto;

import jakarta.validation.Valid;


@RestController
@RequestMapping("/product")
public class ProductController {
	
	
	@Autowired
	private ProductRepository repository;
	
	// listar todos os produtos
	@GetMapping
	public ResponseEntity<List<Product>> getAllProducts() {
		var allProducts = repository.findAll();
		return ResponseEntity.ok(allProducts);
		
	}
	
	
	// listar produto por id
	@GetMapping("/{productId}")
	public ResponseEntity<Product> getProductById(@PathVariable("productId") String productId) {
	
		Product product = repository.findById(productId)
				.orElseThrow(() -> new RuntimeException("Produto não encontrado"));

	
		return ResponseEntity.ok(product);

	}
	
	// cadastrar produto
	@PostMapping
	public ResponseEntity<Product> registerProduct(@RequestBody @Valid RequestProductDto dataDto) {
		System.out.println(dataDto);
		
	
		Product savedProduct = repository.save(new Product(dataDto));
		
		// quando eu coloco só o .ok() eu tenho que colocar o .build() depois
		// quando eu coloco o .ok("alguma coisa") eu não preciso do .build()
		return ResponseEntity.ok(savedProduct);
		
	}
	
	// atualizar produto
	@PutMapping
	public ResponseEntity<Product> updateProduct(@RequestBody @Valid RequestProductDto dataDto) {
		Product product = repository.findById(dataDto.id())
				.orElseThrow(() -> new RuntimeException("Produto não encontrado"));
		product.setName(dataDto.name());
		product.setPrice_in_cents(dataDto.price_in_cents());
		
		return ResponseEntity.ok(repository.save(product));
	}
	
	// deletar produto por id
	@DeleteMapping("/{productId}")
	public ResponseEntity<String> DeleteProductById(@PathVariable("productId") String productId) {
	
		// se nao encontrar o produto, lança uma exceção
	    repository.findById(productId)
				.orElseThrow(() -> new RuntimeException("Produto não encontrado"));

		repository.deleteById(productId);
	
		return ResponseEntity.ok("Produto '"+productId+"' deletado com sucesso");

	}
	
	
	
	

}
