package com.jamp.controller;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jamp.service.OrderManagementService;

@RestController
public class OrderManagementController {
	
	@Autowired
	OrderManagementService orderMngmtService;

	@SuppressWarnings({ "rawtypes", "unchecked" })
	@GetMapping("/initateOrder")
	public ResponseEntity initateOrder(HttpServletRequest request) {
		try {
			return new ResponseEntity<>(orderMngmtService.initateOrder(request),HttpStatus.OK);
		}catch(Exception e) {
			System.out.println("--------------------------------------------------------");
			System.out.println("[LOG] - {Order Management 'Initiation'} (error) :"+e.getMessage());
			e.printStackTrace();
			System.out.println("--------------------------------------------------------");
			return new ResponseEntity(e.getMessage(),HttpStatus.BAD_REQUEST);
		}
	}
}
