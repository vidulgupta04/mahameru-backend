package com.jamp.service;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.jamp.dto.LoginCredentialDTO;
import com.jamp.dto.UserProfileDTO;

public interface LoginService {
	
	public UserProfileDTO loginUser(LoginCredentialDTO loginCreds,HttpServletResponse response) throws Exception;
	public UserProfileDTO loginUser(HttpServletRequest request,HttpServletResponse response) throws Exception;
	public void logoutUser(HttpServletRequest request,HttpServletResponse response) throws Exception;

}
