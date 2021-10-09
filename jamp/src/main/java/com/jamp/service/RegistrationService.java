package com.jamp.service;

import javax.servlet.http.HttpServletRequest;

import com.jamp.dto.Address;
import com.jamp.dto.RegistrationProfileDTO;
import com.jamp.dto.ResetPwdDTO;
import com.jamp.dto.UserProfileDTO;

public interface RegistrationService {

	public void create(RegistrationProfileDTO profile) throws Exception;
	public boolean verifyUser(String userName);
	public UserProfileDTO addAddress(Address address,HttpServletRequest request) throws Exception;
	public UserProfileDTO editAddress(Integer index,Address address,HttpServletRequest request) throws Exception;
	public UserProfileDTO deleteAddress(Integer index,HttpServletRequest request) throws Exception;
	public UserProfileDTO editProfile(HttpServletRequest request) throws Exception;
	public UserProfileDTO updateProfile(HttpServletRequest request,UserProfileDTO userProfileDto) throws Exception;
	public String getUserId(HttpServletRequest request);
	public String resetPassword(HttpServletRequest request,ResetPwdDTO dto) throws Exception;
	public boolean confirmResetPassword(HttpServletRequest request,ResetPwdDTO dto) throws Exception;
}
