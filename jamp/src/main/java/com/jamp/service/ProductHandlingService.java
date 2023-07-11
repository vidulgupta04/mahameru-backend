package com.jamp.service;

import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import com.jamp.dto.ProductDetailsDTO;

public interface ProductHandlingService {

	public void addProductDetails(HttpServletRequest request,ProductDetailsDTO productDetailsDTO) throws Exception;
	public ProductDetailsDTO getProductDetails(String title,int quantity);
	public void increaseQuantity(Map<String, Integer> productDetails);
	public Map<String, Object> getAllProducts(HttpServletRequest request) throws Exception;
	public Map<String, Object> getAllProducts() throws Exception;
	public boolean deleteProduct(String id);
}
