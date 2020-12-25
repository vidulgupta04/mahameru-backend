package com.jamp.service.impl;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import com.jamp.dto.CartDetailsDTO;
import com.jamp.dto.OrderDetailsDTO;
import com.jamp.dto.ProductDetailsDTO;
import com.jamp.entity.Order;
import com.jamp.entity.Product;
import com.jamp.entity.User;
import com.jamp.mapper.OrderManagementMapper;
import com.jamp.mapper.ProductDetailsMapper;
import com.jamp.repository.OrderManagementRepository;
import com.jamp.repository.ProductDetailsRepository;
import com.jamp.repository.UserRepository;
import com.jamp.service.OrderManagementService;
import com.jamp.service.ProductHandlingService;
import com.jamp.utility.JampUtility;

@Service
public class OrderManagementServiceImpl implements OrderManagementService {

	@Autowired
	OrderManagementRepository orderMngmtRepo;

	@Autowired
	ProductDetailsRepository productDetailsRepo;

	@Autowired
	UserRepository userRepo;

	@Autowired
	JampUtility jampUtility;

	@Autowired
	ProductHandlingService productHandlingService;

	@Override
	public OrderDetailsDTO initateOrder(HttpServletRequest request) throws Exception {
		OrderDetailsDTO order = null;
		Set<CartDetailsDTO> cartDetails = new HashSet<>();
		User user = jampUtility.getUser(request);
		if (!ObjectUtils.isEmpty(user)) {
			order = new OrderDetailsDTO();
			order.setUserID(user.get_id());
			cartDetails = user.getCart();
			if (!cartDetails.isEmpty()) {
				List<CartDetailsDTO> staleItems = new ArrayList<CartDetailsDTO>();
				float totalAmount = 0;
				List<ProductDetailsDTO> updateProductDetails = new ArrayList<ProductDetailsDTO>();
				for (CartDetailsDTO cartItem : cartDetails) {
					Optional<Product> product = productDetailsRepo.findById(cartItem.getProductID());
					if (product.isPresent()) {
						ProductDetailsDTO productDTO = ProductDetailsMapper.productEntityToDTOMapper(product.get());
						// Front-End manipulation
						if (cartItem.getQuantity() == 0 || productDTO.getQuantity() == 0) {
							staleItems.add(cartItem);
						} else if (cartItem.getQuantity() > productDTO.getQuantity()) {
							staleItems.add(cartItem);
						} else {
							productDTO.setQuantity(productDTO.getQuantity() - cartItem.getQuantity());
							updateProductDetails.add(productDTO);
						}
						totalAmount = totalAmount + (cartItem.getQuantity() * productDTO.getPrice());
					} else {
						throw new Exception("Product not available");
					}
				}
				if (staleItems.size() > 0) {
					cartDetails.removeAll(staleItems);
					userRepo.save(user);
					throw new Exception("Cart Updated");
				}
				if (updateProductDetails.size() > 0) {
					productDetailsRepo.saveAll(ProductDetailsMapper.productDtoToEntityListMapper(updateProductDetails));
				}
				order.setTotalAmount(totalAmount);
			} else {
				throw new Exception("No Cart details available");
			}
			order.setCart(cartDetails);
			order.setStatus(0);
			order.setOrderDate(new Date().getTime());
			Order initialOrder = OrderManagementMapper.dtoToEntityMapper(order);
			orderMngmtRepo.save(initialOrder);
		} else {
			throw new Exception("User not found");
		}
		return order;
	}

	@Override
	public OrderDetailsDTO confirmOrder(HttpServletRequest request, String transID) throws Exception {
		OrderDetailsDTO orderDetails = new OrderDetailsDTO();
		User user = jampUtility.getUser(request);
		if (!ObjectUtils.isEmpty(user)) {
			Order order = orderMngmtRepo.findByUserID(user.get_id());
			if (!ObjectUtils.isEmpty(order)) {
				order.setTransID(transID);
				order.setStatus(1);
				user.setCart(new HashSet<>());
				userRepo.save(user);
				orderMngmtRepo.save(order);
				orderDetails = OrderManagementMapper.entityToDTOMapper(order);
			} else {
				throw new Exception("Order details not found");
			}
		} else {
			throw new Exception("User not found");
		}
		return orderDetails;
	}

	@Override
	public OrderDetailsDTO revertOrder(HttpServletRequest request) throws Exception {
		OrderDetailsDTO orderDetails = new OrderDetailsDTO();
		Map<String,Integer> productInceaseMap = new HashMap<String, Integer>();
		User user = jampUtility.getUser(request);
		if (!ObjectUtils.isEmpty(user)) {
			Order order = orderMngmtRepo.findByUserID(user.get_id());
			if (!ObjectUtils.isEmpty(order)) {
				for(CartDetailsDTO cart : order.getCart()) {
					productInceaseMap.put(cart.getProductID(), cart.getQuantity());
				}
				productHandlingService.increaseQuantity(productInceaseMap);
				order.setStatus(3);
				orderMngmtRepo.save(order);
				orderDetails = OrderManagementMapper.entityToDTOMapper(order);
			} else {
				throw new Exception("Order details not found");
			}
		} else {
			throw new Exception("User not found");
		}
		return orderDetails;
	}

}
