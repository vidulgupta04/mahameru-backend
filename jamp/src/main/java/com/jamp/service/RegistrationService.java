package com.jamp.service;

import javax.servlet.http.HttpServletRequest;

import com.jamp.dto.RegistrationProfileDTO;
import com.jamp.dto.UserProfileDTO;

public interface RegistrationService {

	public void create(RegistrationProfileDTO profile) throws Exception;
	public boolean verifyUser(String userName);
	public UserProfileDTO editProfile(HttpServletRequest request) throws Exception;
	public UserProfileDTO updateProfile(HttpServletRequest request,UserProfileDTO userProfileDto) throws Exception;
	public String getUserId(HttpServletRequest request);
}
