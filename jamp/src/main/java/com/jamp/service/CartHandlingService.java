package com.jamp.service;

import javax.servlet.http.HttpServletRequest;

import com.jamp.dto.CartDetailsDTO;

public interface CartHandlingService {
	public void updateCart(HttpServletRequest request, CartDetailsDTO cartDetailsDTO) throws Exception;
	

}
