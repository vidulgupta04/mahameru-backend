package com.jamp.controller;

import javax.servlet.http.HttpServletRequest;
import javax.validation.Valid;
import javax.websocket.server.PathParam;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.jamp.dto.CartDetailsDTO;
import com.jamp.dto.ProductDetailsDTO;
import com.jamp.service.CartHandlingService;
import com.jamp.service.ProductHandlingService;

@RestController
public class ProductHandlingController {
	
	@Autowired
	ProductHandlingService productService;
	
	@Autowired
	CartHandlingService cartHandlingService;
	
	@SuppressWarnings({ "unchecked", "rawtypes" })
	@PostMapping("/addProduct")
	public ResponseEntity addProductDetails(HttpServletRequest request,@RequestBody @Valid ProductDetailsDTO productDetailsDTO) {
		try {
			productService.addProductDetails(request,productDetailsDTO);
			return new ResponseEntity<HttpStatus>(HttpStatus.OK);
		}catch(Exception e) {
			System.out.println("--------------------------------------------------------");
			System.out.println("[LOG] - {Adding Product Details} (error) :"+e.getMessage());
			System.out.println("--------------------------------------------------------");
			return new ResponseEntity(e.getMessage(),HttpStatus.BAD_REQUEST);
		}
	}
	
	@SuppressWarnings({ "rawtypes", "unchecked" })
	@PostMapping("/addFeeds")
	public ResponseEntity addFeedDetails(HttpServletRequest request,@RequestBody ProductDetailsDTO productDetailsDTO) {
		try {
			productService.addFeedDetails(productDetailsDTO);
			return new ResponseEntity<HttpStatus>(HttpStatus.OK);
		}catch(Exception e) {
			System.out.println("--------------------------------------------------------");
			System.out.println("[LOG] - {Adding Feeds Details} (error) :"+e.getMessage());
			System.out.println("--------------------------------------------------------");
			return new ResponseEntity(e.getMessage(),HttpStatus.BAD_REQUEST);
		}
	}
	@SuppressWarnings({ "rawtypes", "unchecked" })
	@GetMapping("/getProduct")
	public ResponseEntity getProductDetails(HttpServletRequest request) {
		try {
			return new ResponseEntity(productService.getAllProducts(), HttpStatus.OK);
		} catch (Exception e) {
			System.out.println("--------------------------------------------------------");
			System.out.println("[LOG] - {Getting Product Details} (error) :"+e.getMessage());
			System.out.println("--------------------------------------------------------");
			return new ResponseEntity(e.getMessage(),HttpStatus.BAD_REQUEST);
		}
	}
	@SuppressWarnings({ "rawtypes", "unchecked" })
	@GetMapping("/getFeeds")
	public ResponseEntity getFeedDetails(HttpServletRequest request) {
		try {
			return new ResponseEntity(productService.getAllFeeds(), HttpStatus.OK);
		} catch (Exception e) {
			System.out.println("--------------------------------------------------------");
			System.out.println("[LOG] - {Getting Feeds Details} (error) :"+e.getMessage());
			System.out.println("--------------------------------------------------------");
			return new ResponseEntity(e.getMessage(),HttpStatus.BAD_REQUEST);
		}
	}
	
	@SuppressWarnings({ "rawtypes", "unchecked" })
	@GetMapping("/getAllProduct")
	public ResponseEntity getAllProductDetails(HttpServletRequest request) {
		try {
			return new ResponseEntity(productService.getAllProducts(request), HttpStatus.OK);
		}catch (Exception e) {
			System.out.println("--------------------------------------------------------");
			System.out.println("[LOG] - {Getting All Product Details} (error) :"+e.getMessage());
			System.out.println("--------------------------------------------------------");
			return new ResponseEntity(e.getMessage(),HttpStatus.BAD_REQUEST);
		}
	}
	
	@SuppressWarnings({ "rawtypes", "unchecked" })
	@GetMapping("/getCartDetails")
	public ResponseEntity getCartDetails(HttpServletRequest request) {
		try {
			return new ResponseEntity(cartHandlingService.getCart(request), HttpStatus.OK);
		}catch(Exception e) {
			System.out.println("--------------------------------------------------------");
			System.out.println("[LOG] - {Get Cart Details} (error) :" + e.getStackTrace());
			System.out.println("--------------------------------------------------------");
			return new ResponseEntity(e.getMessage(),HttpStatus.BAD_REQUEST);
		}
	}
	
	@SuppressWarnings({ "rawtypes", "unchecked" })
	@PutMapping("/addProductToCart")
	public ResponseEntity addProductToCart(HttpServletRequest request,@RequestBody CartDetailsDTO cartDetailDTO) {
		try {
			cartHandlingService.updateCart(request, cartDetailDTO);
			return new ResponseEntity<HttpStatus>(HttpStatus.OK);
		}catch(Exception e) {
			System.out.println("--------------------------------------------------------");
			System.out.println("[LOG] - {Adding Product Details} (error) :"+e.getMessage());
			System.out.println("--------------------------------------------------------");
			return new ResponseEntity(e.getMessage(),HttpStatus.BAD_REQUEST);
		}
	}
	
	@SuppressWarnings({ "rawtypes", "unchecked" })
	@DeleteMapping("/deleteProduct")
	public ResponseEntity deleteProduct(HttpServletRequest request,@RequestBody String id) {
		try {
			productService.deleteProduct(id);
			return new ResponseEntity<HttpStatus>(HttpStatus.OK);
		}catch(Exception e) {
			System.out.println("--------------------------------------------------------");
			System.out.println("[LOG] - {Adding Product Details} (error) :"+e.getMessage());
			System.out.println("--------------------------------------------------------");
			return new ResponseEntity(e.getMessage(),HttpStatus.BAD_REQUEST);
		}
	}
}
