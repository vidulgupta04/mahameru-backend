package com.jamp.mapper;

import java.util.ArrayList;
import java.util.List;

import org.springframework.util.ObjectUtils;

import com.jamp.dto.CartDetailsDTO;
import com.jamp.dto.ProductDetailsDTO;
import com.jamp.entity.Product;

public class ProductDetailsMapper {


	public static Product productDtoToEntityMapper(ProductDetailsDTO productDetailsDTO) {
		Product product = new Product();
		if(productDetailsDTO!=null) {
			product.set_id(productDetailsDTO.get_id());
			product.setTitle(productDetailsDTO.getTitle());
			product.setDescription(productDetailsDTO.getDescription());
			product.setQuantity(productDetailsDTO.getQuantity());
			product.setPrice(productDetailsDTO.getPrice());
			product.setCategoryDetails(productDetailsDTO.getCategoryDetails());
		}
		return product;
		
	}
	
	public static ProductDetailsDTO productEntityToDTOMapper(Product product) {
		ProductDetailsDTO dto = new ProductDetailsDTO();
		if(product!=null) {
			dto.set_id(product.get_id());
			dto.setTitle(product.getTitle());
			dto.setDescription(product.getDescription());
			dto.setQuantity(product.getQuantity());
			dto.setPrice(product.getPrice());
			dto.setCategoryDetails(product.getCategoryDetails());
		}
		return dto;
	}
	
	public static CartDetailsDTO productEntityToCartObjectDTOMapper(Product product) {
		CartDetailsDTO dto = new CartDetailsDTO();
		if(product!=null) {
			dto.setProductID(product.get_id());
		}
		return dto;
	}
	
	
	public static List<Product> productDtoToEntityListMapper(List<ProductDetailsDTO> productDetailsDTOList) {
		List<Product> products = new ArrayList<>();
		if(!ObjectUtils.isEmpty(productDetailsDTOList)) {
			for(ProductDetailsDTO productDetailsDTO : productDetailsDTOList) {
				Product product = new Product();
				product.set_id(productDetailsDTO.get_id());
				product.setTitle(productDetailsDTO.getTitle());
				product.setDescription(productDetailsDTO.getDescription());
				product.setQuantity(productDetailsDTO.getQuantity());
				product.setPrice(productDetailsDTO.getPrice());
				product.setCategoryDetails(productDetailsDTO.getCategoryDetails());
				products.add(product);
			}
		}
		return products;
		
	}
	public static List<ProductDetailsDTO> productEntityToDtoListMapper(List<Product> productList) {
		List<ProductDetailsDTO> products = new ArrayList<>();
		if(!ObjectUtils.isEmpty(productList)) {
			for(Product productEntity : productList) {
				ProductDetailsDTO product = new ProductDetailsDTO();
				product.set_id(productEntity.get_id());
				product.setTitle(productEntity.getTitle());
				product.setDescription(productEntity.getDescription());
				product.setQuantity(productEntity.getQuantity());
				product.setPrice(productEntity.getPrice());
				product.setCategoryDetails(productEntity.getCategoryDetails());
				products.add(product);
			}
		}
		return products;
		
	}
}

