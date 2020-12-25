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
			order.setOrderDate(dto.getOrderDate());
		}
		return order;
	}
	
	public static OrderDetailsDTO entityToDTOMapper(Order orderEntity) {
		OrderDetailsDTO dto = new OrderDetailsDTO();
		if(!ObjectUtils.isEmpty(orderEntity)) {
			dto.setUserID(orderEntity.getUserID());
			dto.setTransID(orderEntity.getTransID());
			dto.setCart(orderEntity.getCart());
			dto.setTotalAmount(orderEntity.getTotalAmount());
			dto.setStatus(orderEntity.getStatus());
			dto.setOrderDate(orderEntity.getOrderDate());
		}
		return dto;
	}

}
