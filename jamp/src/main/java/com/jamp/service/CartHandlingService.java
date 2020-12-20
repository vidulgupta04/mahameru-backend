package com.jamp.service;

import java.util.List;
import javax.servlet.http.HttpServletRequest;

import com.jamp.dto.CartDetailsDTO;
import com.jamp.dto.ProductDetailsDTO;

public interface CartHandlingService {
	public void updateCart(HttpServletRequest request, CartDetailsDTO cartDetailsDTO) throws Exception;

	public List<ProductDetailsDTO> getCart(HttpServletRequest request) throws Exception;

}
