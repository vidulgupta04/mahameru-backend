package com.jamp.service;

import java.util.Map;

import com.jamp.dto.ProductDetailsDTO;

public interface ProductHandlingService {

	public void addProductDetails(ProductDetailsDTO productDetailsDTO);
	public ProductDetailsDTO getProductDetails(String title,int quantity);
	public void increaseQuantity(Map<String, Integer> productDetails);
}
