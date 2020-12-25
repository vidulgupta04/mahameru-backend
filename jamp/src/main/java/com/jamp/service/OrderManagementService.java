package com.jamp.service;

import javax.servlet.http.HttpServletRequest;

import com.jamp.dto.OrderDetailsDTO;

public interface OrderManagementService {
	public OrderDetailsDTO initateOrder(HttpServletRequest request) throws Exception;
	public OrderDetailsDTO confirmOrder(HttpServletRequest request,String transID) throws Exception;
	public OrderDetailsDTO revertOrder(HttpServletRequest request) throws Exception;

}
