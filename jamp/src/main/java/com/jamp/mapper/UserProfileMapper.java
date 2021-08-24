package com.jamp.mapper;

import java.util.ArrayList;

import org.springframework.util.ObjectUtils;

import com.jamp.dto.UserProfileDTO;
import com.jamp.entity.Profile;

import io.micrometer.core.instrument.util.StringUtils;

public class UserProfileMapper {
	
	public static UserProfileDTO userProfileMapper(Profile userProfile,int roleID) throws Exception {
		if(ObjectUtils.isEmpty(userProfile) && ObjectUtils.isEmpty(roleID)) {
			throw new Exception("User details unavailable");
		}else {
			UserProfileDTO userProfileDTO = new UserProfileDTO();
			userProfileDTO.setFirstName(userProfile.getFirstName());
			if(!StringUtils.isEmpty(userProfile.getLastName())) {
				userProfileDTO.setLastName(userProfile.getLastName());
			}else {
				userProfileDTO.setLastName("");
			}
			if(!StringUtils.isEmpty(userProfile.getCompanyName())) {
				userProfileDTO.setCompanyName(userProfile.getCompanyName());
			}else {
				userProfileDTO.setCompanyName("");
			}
			if(!StringUtils.isEmpty(userProfile.getMobileNo())) {
				userProfileDTO.setMobileNo(userProfile.getMobileNo());
			}else {
				userProfileDTO.setMobileNo("");
			}
			if(!StringUtils.isEmpty(userProfile.getGstNo())) {
				userProfileDTO.setGstNo(userProfile.getGstNo());
			}else {
				userProfileDTO.setGstNo("");
			}
			if(!StringUtils.isEmpty(userProfile.getEmail())) {
				userProfileDTO.setEmail(userProfile.getEmail());
			}else {
				userProfileDTO.setEmail("");
			}
			if(!ObjectUtils.isEmpty(userProfile.getAddresses())) {
				userProfileDTO.setAddresses(userProfile.getAddresses());
			}else {
				userProfileDTO.setAddresses(new ArrayList<>());
			}
			userProfileDTO.setVerified(userProfile.isVerified());
			userProfileDTO.setRoleId(roleID);
			return userProfileDTO;
		}
	}
}
