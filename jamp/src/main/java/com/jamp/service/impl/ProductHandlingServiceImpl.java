package com.jamp.service.impl;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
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
import com.jamp.service.ProductHandlingService;
import com.jamp.service.RegistrationService;

@Service
public class ProductHandlingServiceImpl implements ProductHandlingService{
	
	@Autowired
	RegistrationService registrationService;
	
	@Autowired
	UserRepository userRepo;
	
	@Autowired
	ProductDetailsRepository productDetailsRepo;
	
	@Override
	public void addProductDetails(HttpServletRequest request,ProductDetailsDTO productDetailsDTO) throws Exception {
		Product newProduct = new Product();
		newProduct = ProductDetailsMapper.productDtoToEntityMapper(productDetailsDTO);
		productDetailsRepo.save(newProduct);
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
			Set<CartDetailsDTO> setOfCart = null;
			setOfCart = userDetails.getCart();
			if (ObjectUtils.isEmpty(setOfCart)) {
				setOfCart = new HashSet<CartDetailsDTO>();
			}
			CartDetailsDTO product = new CartDetailsDTO();
			product.setProductID(newProduct.get_id());
			setOfCart.add(product);
			userDetails.setCart(setOfCart);
			userRepo.save(userDetails);
		}else {
			throw new Exception("User Invalid");
		}
	}

	@Override
	public ProductDetailsDTO getProductDetails(String title,int quantity) {
		ProductDetailsDTO productDTO = new ProductDetailsDTO();
		List<Product> listOfProducts = new ArrayList<>();
		listOfProducts.add(productDetailsRepo.findByTitleAndQuantity(title, quantity));
		productDTO = ProductDetailsMapper.productEntityToDTOMapper(listOfProducts.get(0));
		return productDTO;
	}

	@Override
	//Mapping Product ID & Quantity
	public void increaseQuantity(Map<String, Integer> productDetails) {
		List<String> productIds = new ArrayList<String>();
		if(!ObjectUtils.isEmpty(productDetails)) {
			for(String productID : productDetails.keySet()) {
				productIds.add(productID);
			}
			List<Product> listOfProducts = productDetailsRepo.findBy_id(productIds);
			System.out.println("LIST :: "+listOfProducts);
			if(!ObjectUtils.isEmpty(listOfProducts)) {
				for(Product product : listOfProducts) {
					product.setQuantity(product.getQuantity() + productDetails.get(product.get_id()));
				}
				productDetailsRepo.saveAll(listOfProducts);
			}
		}
		
	}
	
	
}
