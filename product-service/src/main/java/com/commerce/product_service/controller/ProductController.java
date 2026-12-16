package com.commerce.product_service.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.commerce.product_service.dto.ProductRequest;
import com.commerce.product_service.dto.ProductResponse;
import com.commerce.product_service.service.ProductService;

@RestController
@RequestMapping("/product")
public class ProductController {

	private final ProductService productService;

	public ProductController(ProductService productService) {
		this.productService = productService;
	}

	@GetMapping("/{id}")
	public ProductResponse getProduct(@PathVariable("id") Long id) {
		return this.productService.getProductById(id);

	}

	@PostMapping("/save")
	public ResponseEntity<String> save(@RequestBody ProductRequest productRequest) {

		this.productService.saveProduct(productRequest);

		return ResponseEntity.status(HttpStatus.OK).body("ORDER-CREATED");
	}

}
