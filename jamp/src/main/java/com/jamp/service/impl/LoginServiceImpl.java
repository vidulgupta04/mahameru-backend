package com.jamp.service.impl;


import java.util.Date;

import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import com.jamp.dto.LoginCredentialDTO;
import com.jamp.dto.UserProfileDTO;
import com.jamp.entity.User;
import com.jamp.entity.UserAuth;
import com.jamp.mapper.UserProfileMapper;
import com.jamp.repository.ProfileRepository;
import com.jamp.repository.RoleRepository;
import com.jamp.repository.UserAuthRepository;
import com.jamp.repository.UserRepository;
import com.jamp.service.LoginService;

@Service
public class LoginServiceImpl implements LoginService {
	
	@Autowired
	UserRepository userRepo;
	
	@Autowired
	ProfileRepository profileRepo;
	
	@Autowired
	RoleRepository roleRepo;
	
	@Autowired
	UserAuthRepository userAuthRepo;
	
	@Override
	public UserProfileDTO loginUser(LoginCredentialDTO loginCreds,HttpServletResponse response) throws Exception{
		User user = userRepo.findByUsernameAndPassword(loginCreds.getUsername(), loginCreds.getPassword());
		if(ObjectUtils.isEmpty(user)) {
			throw new Exception("Invalid Username Password");
		}else {
				saveUserAuth(null,  user,response);
				return UserProfileMapper.userProfileMapper(user.getUserProfile(),user.getRole().getRoleId());
			}
		
	}

	@Override
	public UserProfileDTO loginUser(HttpServletRequest request,HttpServletResponse response) throws Exception {
		String authToken = request.getHeader("Authorization");
		String userAuthCookie = null;
		//Cookie[] cookie = request.getCookies();
		if(ObjectUtils.isEmpty(authToken)) {
			throw new Exception("Invalid User Request");
		}else {
			userAuthCookie = authToken.split("=")[1];
//			for(Cookie cookieArray : cookie) {
//				if(cookieArray.getName().equals("User-Auth")) {
//					userAuthCookie=cookieArray.getValue();
//				}
			
			}
			UserAuth userAuthVerification = null;
			if(!ObjectUtils.isEmpty(userAuthCookie))
				userAuthVerification = userAuthRepo.findByUserAuthValue(userAuthCookie);
			if(ObjectUtils.isEmpty(userAuthVerification)) {
				throw new Exception("Invalid User Cookie");
			}else {
				saveUserAuth(userAuthVerification,  userAuthVerification.getUserProfile(), response);
				return UserProfileMapper.userProfileMapper(userAuthVerification.getUserProfile().getUserProfile(),userAuthVerification.getUserProfile().getRole().getRoleId());
			}
	}
	
	private void saveUserAuth(UserAuth userAuth,User user,HttpServletResponse response) {
		if(!ObjectUtils.isEmpty(userAuth)) {
			userAuthRepo.delete(userAuth);
		}
		String authValue=user.get_id()+"."+String.valueOf(user.getUserProfile().getCreationTime())+"."+String.valueOf(new Date().getTime());
		userAuth = new UserAuth();
		userAuth.setUserAuthValue(authValue);
		userAuth.setUserProfile(user);
		userAuthRepo.save(userAuth);
		response.addCookie(new Cookie("User-Auth", authValue));
	}

	@Override
	public void logoutUser(HttpServletRequest request, HttpServletResponse response) throws Exception {
		UserAuth userAuth = new UserAuth();
		Cookie[] cookie = request.getCookies();
		String userAuthCookie = null;
		for(Cookie cookieArray : cookie) {
			if(cookieArray.getName().equals("User-Auth")) {
				userAuthCookie=cookieArray.getValue();
			}
		}
		userAuth = userAuthRepo.findByUserAuthValue(userAuthCookie);
		if(!ObjectUtils.isEmpty(userAuth)) {
			userAuthRepo.delete(userAuth);
		}
		response.addCookie(new Cookie("User-Auth",""));
	}

}
