package com.jamp.controller;

import javax.servlet.http.HttpServletRequest;
import javax.validation.Valid;
import javax.websocket.server.PathParam;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.jamp.dto.Address;
import com.jamp.dto.RegistrationProfileDTO;
import com.jamp.dto.ResetPwdDTO;
import com.jamp.dto.UserProfileDTO;
import com.jamp.service.RegistrationService;

@RestController
public class RegistrationController {
	
	@Autowired
	private RegistrationService register;
	

	@SuppressWarnings({ "unchecked", "rawtypes" })
	@PostMapping("/register")
	private ResponseEntity<HttpStatus> registerUser(@RequestBody @Valid RegistrationProfileDTO profile) {
		try {
			register.create(profile);
			return new ResponseEntity<HttpStatus>(HttpStatus.OK);
		}catch(Exception e) {
			System.out.println("--------------------------------------------------------");
			System.out.println("[LOG] - {User Profile Creation} (error) :"+e.getMessage());
			System.out.println("--------------------------------------------------------");
			return new ResponseEntity(e.getMessage(),HttpStatus.BAD_REQUEST);
		}
	}
	
	@SuppressWarnings({ "unchecked", "rawtypes" })
	@PostMapping("/addAddress")
	private ResponseEntity<HttpStatus> addAddress(@RequestBody Address address,HttpServletRequest request) {
		try {
			register.addAddress(address, request);
			return new ResponseEntity<HttpStatus>(HttpStatus.OK);
		}catch(Exception e) {
			System.out.println("--------------------------------------------------------");
			System.out.println("[LOG] - {User Profile Creation} (error) :"+e.getMessage());
			System.out.println("--------------------------------------------------------");
			return new ResponseEntity(e.getMessage(),HttpStatus.BAD_REQUEST);
		}
	}
	
	@SuppressWarnings({ "unchecked", "rawtypes" })
	@PutMapping("/editAddress/{index}")
	private ResponseEntity<HttpStatus> editAddress(@PathVariable Integer index,@RequestBody Address address,HttpServletRequest request) {
		try {
			register.editAddress(index,address, request);
			return new ResponseEntity<HttpStatus>(HttpStatus.OK);
		}catch(Exception e) {
			System.out.println("--------------------------------------------------------");
			System.out.println("[LOG] - {User Profile Creation} (error) :"+e.getMessage());
			System.out.println("--------------------------------------------------------");
			return new ResponseEntity(e.getMessage(),HttpStatus.BAD_REQUEST);
		}
	}
	
	@SuppressWarnings({ "unchecked", "rawtypes" })
	@DeleteMapping("/deleteAddress/{index}")
	private ResponseEntity<HttpStatus> deleteAddress(@PathVariable Integer index,HttpServletRequest request) {
		try {
			register.deleteAddress(index, request);
			return new ResponseEntity<HttpStatus>(HttpStatus.OK);
		}catch(Exception e) {
			System.out.println("--------------------------------------------------------");
			System.out.println("[LOG] - {User Profile Creation} (error) :"+e.getMessage());
			System.out.println("--------------------------------------------------------");
			return new ResponseEntity(e.getMessage(),HttpStatus.BAD_REQUEST);
		}
	}
	
	@GetMapping("/verifyUserName")
	private ResponseEntity<?> verifyUserName(@PathParam("userName")String userName) {
		return new ResponseEntity<>(register.verifyUser(userName),HttpStatus.OK);
	}
	@GetMapping("/editProfile")
	private ResponseEntity<?> editProfile(HttpServletRequest request) throws Exception {
		return new ResponseEntity<>(register.editProfile(request),HttpStatus.OK);
	}
	@PutMapping("/updateProfile")
	private ResponseEntity<?> updateProfile(@RequestBody UserProfileDTO userProfile, HttpServletRequest request) throws Exception {
		return new ResponseEntity<>(register.updateProfile(request, userProfile),HttpStatus.OK);
	}
	
	@PostMapping("/resetPassword")
	private ResponseEntity<?> resetPassword(@RequestBody ResetPwdDTO userProfile, HttpServletRequest request) throws Exception {
		String id="";
		id=register.resetPassword(request, userProfile);
		if(id!=null) {
			return new ResponseEntity<>(id,HttpStatus.OK);
		}else {
			return new ResponseEntity<>(id,HttpStatus.NOT_FOUND);
		}
	}
	@PostMapping("/confirmResetPassword")
	private ResponseEntity<?> confirmResetPassword(@RequestBody ResetPwdDTO userProfile, HttpServletRequest request) throws Exception {
		if(register.confirmResetPassword(request, userProfile)) {
			return new ResponseEntity<>(true,HttpStatus.OK);
		}else {
			return new ResponseEntity<>(false,HttpStatus.NOT_ACCEPTABLE);
		}
	}
}
