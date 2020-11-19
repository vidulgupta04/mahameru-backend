package com.jamp.service.impl;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import com.jamp.dto.CartDetailsDTO;
import com.jamp.entity.Product;
import com.jamp.entity.User;
import com.jamp.repository.ProductDetailsRepository;
import com.jamp.repository.UserRepository;
import com.jamp.service.CartHandlingService;
import com.jamp.service.RegistrationService;

@Service
public class CartHandlingServiceImpl implements CartHandlingService {

	@Autowired
	RegistrationService registrationService;

	@Autowired
	UserRepository userRepo;

	@Autowired
	ProductDetailsRepository productDetailsRepo;

	@Override
	public void updateCart(HttpServletRequest request, CartDetailsDTO cartDetailsDTO) throws Exception {
		String userId = null;
		User userDetails = null;
		if (ObjectUtils.isEmpty(request.getCookies())) {
			throw new Exception("User Invalid");
		}
		for (Cookie cookie : request.getCookies()) {
			if (cookie.getName().equals("User-Auth")) {
				userId = registrationService.getUserId(request);
			}
		}
		Optional<User> user = userRepo.findById(userId);
		if (user.isPresent()) {
			userDetails = user.get();
			Optional<Product> product = productDetailsRepo.findById(cartDetailsDTO.getProductID());
			if (product.isPresent()) {
				//List<CartDetailsDTO> listOfCart = null;
				Set<CartDetailsDTO> setOfCart = null;
				setOfCart = userDetails.getCart();
				if (ObjectUtils.isEmpty(setOfCart)) {
					setOfCart = new HashSet<CartDetailsDTO>();
				}
				for (CartDetailsDTO cartItems : setOfCart) {
					if (cartItems.getProductID().equals(product.get().get_id())) {
						cartItems.setQuantity(cartItems.getQuantity() + cartDetailsDTO.getQuantity());
					}
					else {
						setOfCart.add(cartDetailsDTO);		
					}
				}
				userDetails.setCart(setOfCart);
				userRepo.save(userDetails);
			}
		}
	}

}
