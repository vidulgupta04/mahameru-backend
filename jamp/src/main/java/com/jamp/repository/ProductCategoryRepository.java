package com.jamp.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.jamp.entity.Category;

public interface ProductCategoryRepository extends MongoRepository<Category, String> {
	

}
