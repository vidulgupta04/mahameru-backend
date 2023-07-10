package com.jamp.controller;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.util.ObjectUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.jamp.dto.LoginCredentialDTO;
import com.jamp.dto.UserProfileDTO;
import com.jamp.service.LoginService;

@RestController
public class LoginController {

	@Autowired
	LoginService loginService;
	
	@SuppressWarnings({ "rawtypes", "unchecked" })
	@PostMapping("/login")
	private ResponseEntity loginUser(@RequestBody @Valid LoginCredentialDTO loginCreds,HttpServletResponse response) {
		try {
			UserProfileDTO userProfileDTO = loginService.loginUser(loginCreds,response);
			if(!ObjectUtils.isEmpty(userProfileDTO)) {
				return new ResponseEntity(userProfileDTO,HttpStatus.OK);
			}else {
				return new ResponseEntity("Server Error",HttpStatus.BAD_REQUEST);
			}
		}catch (Exception e) {
			System.out.println("--------------------------------------------------------");
			System.out.println("[LOG] - {User Profile Creation} (error) :"+e.getMessage());
			e.printStackTrace();
			System.out.println("--------------------------------------------------------");
			return new ResponseEntity(e.getMessage(),HttpStatus.BAD_REQUEST);
		}
	}
	@SuppressWarnings({ "rawtypes", "unchecked" })
	@GetMapping("/userAuthVerify")
	private ResponseEntity maintainLoggedInUser(HttpServletRequest request,HttpServletResponse response) {
		try {
			UserProfileDTO userProfileDTO = loginService.loginUser(request,response);
			if(!ObjectUtils.isEmpty(userProfileDTO)) {
				return new ResponseEntity(userProfileDTO,HttpStatus.OK);
			}else {
				return new ResponseEntity("Server Error",HttpStatus.BAD_REQUEST);
			}
		}catch (Exception e) {
			/*
			 * System.out.println("--------------------------------------------------------"
			 * ); System.out.println("[LOG] - {User Profile Creation} (error) :");//+e.
			 * getMessage());
			 * System.out.println("--------------------------------------------------------"
			 * );
			 */
			return new ResponseEntity(e.getMessage(),HttpStatus.BAD_REQUEST);
		}
	}
	@SuppressWarnings({ "rawtypes", "unchecked" })
	@GetMapping("/logout")
	private ResponseEntity logoutUser(HttpServletRequest request,HttpServletResponse response) {
		try {
			loginService.logoutUser(request,response);
			return new ResponseEntity(true,HttpStatus.OK);
		}catch (Exception e) {
			System.out.println("--------------------------------------------------------");
			System.out.println("[LOG] - {User Profile Creation} (error) :"+e.getMessage());
			System.out.println("--------------------------------------------------------");
			return new ResponseEntity(e.getMessage(),HttpStatus.BAD_REQUEST);
		}
	}
}
