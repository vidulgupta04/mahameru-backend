package com.jamp.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.jamp.entity.Product;

public interface ProductDetailsRepository extends MongoRepository<Product, String> {
	public Product findByTitleAndQuantity(String title,int quantity);
}
