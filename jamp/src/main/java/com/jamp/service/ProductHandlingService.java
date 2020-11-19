package com.jamp.service;

import com.jamp.dto.ProductDetailsDTO;

public interface ProductHandlingService {

	public void addProductDetails(ProductDetailsDTO productDetailsDTO);
	public ProductDetailsDTO getProductDetails(String title,int quantity);
}
