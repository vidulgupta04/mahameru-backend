package com.jamp.repository;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;

import com.jamp.entity.Product;

public interface ProductDetailsRepository extends MongoRepository<Product, String> {
	public Product findByTitleAndQuantity(String title,int quantity);
	List<Product> findAllBy_idIn(List<String> _id);
	@Query(value = "{'categoryDetails.pin_code':?0}")
	List<Product> findAllByPinCode(String pinCodes);
}
