package com.jamp.service.impl;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;

import org.bson.Document;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.CriteriaDefinition;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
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
import com.jamp.utility.CacheUtility;

@Service
public class ProductHandlingServiceImpl implements ProductHandlingService{
	
	@Autowired
	RegistrationService registrationService;
	
	@Autowired
	UserRepository userRepo;
	
	@Autowired
	ProductDetailsRepository productDetailsRepo;
	
	@Autowired
	CacheUtility cacheUtil;
	
	@Autowired
	MongoTemplate mongoTemplate;
	
	@Transactional
	@Override
	public void addProductDetails(HttpServletRequest request,ProductDetailsDTO productDetailsDTO) throws Exception {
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
		Product newProduct = new Product();
		newProduct = ProductDetailsMapper.productDtoToEntityMapper(productDetailsDTO);
		if(newProduct.get_id()==null) {
			newProduct.setSubmitDate(new Date().getTime());
			newProduct.setUpdatedDate(new Date().getTime());
		}
		else if(productDetailsRepo.findById(newProduct.get_id()).isPresent()){
			newProduct.setSubmitDate(productDetailsRepo.findById(newProduct.get_id()).get().getSubmitDate());
			newProduct.setUpdatedDate(new Date().getTime());
		}
			
		productDetailsRepo.save(newProduct);
		Optional<User> user = userRepo.findById(userId);
		if (user.isPresent()) {
			userDetails = user.get();
			Set<CartDetailsDTO> setOfCart = null;
			setOfCart = userDetails.getCart();
			if (ObjectUtils.isEmpty(setOfCart)) {
				setOfCart = new HashSet<CartDetailsDTO>();
			}
			CartDetailsDTO product = ProductDetailsMapper.productEntityToCartObjectDTOMapper(newProduct);
			//product.setProductID(newProduct.get_id());
			
			if(!setOfCart.contains(product))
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
			List<Product> listOfProducts = productDetailsRepo.findAllBy_idIn(productIds);
			System.out.println("LIST :: "+listOfProducts);
			if(!ObjectUtils.isEmpty(listOfProducts)) {
				for(Product product : listOfProducts) {
					product.setQuantity(product.getQuantity() + productDetails.get(product.get_id()));
				}
				productDetailsRepo.saveAll(listOfProducts);
			}
		}
		
	}

	@SuppressWarnings("static-access")
	@Override
	public Map<String,Object> getAllProducts(HttpServletRequest request) throws Exception {
		String userId = "";
		User userDetails = null;
		Map<String,Object> mapOfData = new HashMap<>();
		List<ProductDetailsDTO> listOfProducts = new ArrayList<ProductDetailsDTO>();
		List<Product> listOfProductEntity = new ArrayList<Product>();
		List<String> productIdList = new ArrayList<String>();
		if (!ObjectUtils.isEmpty(request.getCookies())) {
			for (Cookie cookie : request.getCookies()) {
				if (cookie.getName().equals("User-Auth")) {
					userId = registrationService.getUserId(request);
				}
			}	
		}
		Optional<User> user = userRepo.findById(userId);
		if (user.isPresent()) {
			userDetails = user.get();
			Set<CartDetailsDTO> products = userDetails.getCart();
			if(products!=null && !products.isEmpty()) {
				for(CartDetailsDTO product : products) {
					productIdList.add(product.getProductID());
				}
				listOfProductEntity = productDetailsRepo.findAllBy_idIn(productIdList);
				if(!listOfProductEntity.isEmpty()) {
					listOfProducts.addAll(ProductDetailsMapper.productEntityToDtoListMapper(listOfProductEntity));
				}
			}
		}
		Collections.reverse(listOfProducts);
		Query query = new Query();
		query.with(Sort.by(Sort.Direction.DESC, "submitDate"));
		query.addCriteria(new Criteria().where("categoryDetails").ne(null));
		mapOfData.put("UserData", listOfProducts);
		mapOfData.put("AllData",mongoTemplate.find(query,Product.class));
		mapOfData.put("cropNames",cacheUtil.getCropNames());
		//listOfProducts.addAll(ProductDetailsMapper.productEntityToDtoListMapper(productDetailsRepo.findAll()));
		return mapOfData;
	}

	@Override
	public boolean deleteProduct(String id) {
		productDetailsRepo.deleteById(id);
		return true;
	}

	@SuppressWarnings("static-access")
	@Override
	public Map<String, Object> getAllProducts() throws Exception {
		Map<String,Object> mapOfData = new HashMap<>();
		Query query = new Query();
		query.addCriteria(new Criteria().where("categoryDetails").ne(null));
		final Pageable pageableRequest = PageRequest.of(0, 10);
		query.with(pageableRequest);
		query.with(Sort.by(Sort.Direction.DESC, "submitDate"));
		mapOfData.put("AllData",  mongoTemplate.find(query,Product.class));
		return mapOfData;
	}

	@Override
	public void addFeedDetails(ProductDetailsDTO productDetailsDTO) throws Exception {
		Product newProduct = new Product();
		newProduct = ProductDetailsMapper.productDtoToEntityMapper(productDetailsDTO);
		newProduct.setSubmitDate(new Date().getTime());
		productDetailsRepo.save(newProduct);
	}

	@SuppressWarnings("static-access")
	@Override
	public Map<String, Object> getAllFeeds() throws Exception {
		Map<String,Object> mapOfData = new HashMap<>();
		Query query = new Query();
		query.addCriteria(new Criteria().where("categoryDetails").is(null));
		//query.with(Sort.by(Sort.Direction.ASC, "submitDate"));
		mapOfData.put("AllData",  mongoTemplate.find(query,Product.class));
		return mapOfData;
	}
	
	
}
