package com.commerce.product_service.service;

import org.springframework.stereotype.Service;

import com.commerce.product_service.dto.ProductRequest;
import com.commerce.product_service.dto.ProductResponse;
import com.commerce.product_service.entity.Product;
import com.commerce.product_service.exception.ProductNotFoundException;
import com.commerce.product_service.repository.ProductRepository;

import jakarta.transaction.Transactional;

@Service
public class ProductService {

	private final ProductRepository productRepository;

	public ProductService(ProductRepository productRepository) {
		this.productRepository = productRepository;
	}

	public ProductResponse getProductById(Long id) {

		Product product = this.productRepository.findById(id).get();

		if (product == null) {
			throw new ProductNotFoundException("No product found for " + id);
		}

		return mapToProductResponse(product);
	}

	private ProductResponse mapToProductResponse(Product product) {
		return new ProductResponse(product.getId(), product.getName(), product.getPrice(), product.getQty());
	}

	@Transactional
	public void saveProduct(ProductRequest input) {
		Product product = new Product();
		product.setName(input.getProductName());
		product.setPrice(input.getPrice());
		product.setQty(input.getQty());

		this.productRepository.save(product);

	}

}
