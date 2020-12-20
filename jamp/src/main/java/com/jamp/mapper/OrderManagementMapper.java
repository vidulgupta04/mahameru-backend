package com.jamp.mapper;

import org.springframework.util.ObjectUtils;

import com.jamp.dto.OrderDetailsDTO;
import com.jamp.entity.Order;

public class OrderManagementMapper {
	
	public static Order dtoToEntityMapper(OrderDetailsDTO dto) {
		Order order = new Order();
		if(!ObjectUtils.isEmpty(dto)) {
			order.setUserID(dto.getUserID());
			order.setTransID(dto.getTransID());
			order.setCart(dto.getCart());
			order.setTotalAmount(dto.getTotalAmount());
			order.setStatus(dto.getStatus());
		}
		return order;
	}

}
