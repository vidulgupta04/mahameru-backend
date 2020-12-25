package com.jamp.service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import com.jamp.dto.ProductDetailsDTO;
import com.jamp.entity.Product;
import com.jamp.mapper.ProductDetailsMapper;
import com.jamp.repository.ProductDetailsRepository;
import com.jamp.service.ProductHandlingService;

@Service
public class ProductHandlingServiceImpl implements ProductHandlingService{

	@Autowired
	ProductDetailsRepository productDetailsRepo;
	
	@Override
	public void addProductDetails(ProductDetailsDTO productDetailsDTO) {
		Product newProduct = new Product();
		newProduct = ProductDetailsMapper.productDtoToEntityMapper(productDetailsDTO);
		productDetailsRepo.save(newProduct);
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
