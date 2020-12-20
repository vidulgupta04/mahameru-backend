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
import com.jamp.dto.ProductDetailsDTO;
import com.jamp.entity.Product;
import com.jamp.entity.User;
import com.jamp.mapper.ProductDetailsMapper;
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
				// List<CartDetailsDTO> listOfCart = null;
				Set<CartDetailsDTO> setOfCart = null;
				setOfCart = userDetails.getCart();
				if (ObjectUtils.isEmpty(setOfCart)) {
					setOfCart = new HashSet<CartDetailsDTO>();
				}
				for (CartDetailsDTO cartItems : setOfCart) {
					if (cartItems.getProductID().equals(product.get().get_id())) {
						cartItems.setQuantity(cartItems.getQuantity() + cartDetailsDTO.getQuantity());
					} else {
						setOfCart.add(cartDetailsDTO);
					}
				}
				userDetails.setCart(setOfCart);
				userRepo.save(userDetails);
			}
		}
	}

	@Override
	public List<ProductDetailsDTO> getCart(HttpServletRequest request) throws Exception {
		String userId = null;
		Set<CartDetailsDTO> cartDetails = new HashSet<>(); 
		User updateUserEntity = null;
		List<ProductDetailsDTO> productDetails = new ArrayList<ProductDetailsDTO>();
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
			updateUserEntity = user.get();
			cartDetails = updateUserEntity.getCart();
		}
		if (!cartDetails.isEmpty()) {
			List<CartDetailsDTO> staleItems = new ArrayList<CartDetailsDTO>();
			for (CartDetailsDTO cartItem : cartDetails) {
				Optional<Product> product = productDetailsRepo.findById(cartItem.getProductID());
				if (product.isPresent()) {
					ProductDetailsDTO productDTO = ProductDetailsMapper.productEntityToDTOMapper(product.get());
					if(cartItem.getQuantity()==0 || productDTO.getQuantity()==0) {
						productDTO.setCartStatus(-1);
						staleItems.add(cartItem);
					}
					//Front-End manipulation
					else if (cartItem.getQuantity() > productDTO.getQuantity()) {
						productDTO.setCartStatus(1);
						cartItem.setQuantity(productDTO.getQuantity());
					} else {
						productDTO.setQuantity(cartItem.getQuantity());
						productDTO.setCartStatus(0);
					}
					productDetails.add(productDTO);
				}
			}
			cartDetails.removeAll(staleItems);
			userRepo.save(updateUserEntity);
		}
		return productDetails;
	}
}
