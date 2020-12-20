package com.jamp.utility;

import java.util.Optional;

import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.util.ObjectUtils;

import com.jamp.entity.User;
import com.jamp.repository.UserRepository;
import com.jamp.service.RegistrationService;

@Component
public class JampUtility {
	
	@Autowired
	RegistrationService registrationService;
	
	@Autowired
	UserRepository userRepo;
	
	public User getUser(HttpServletRequest request) throws Exception {
		String userId = null;
		if (ObjectUtils.isEmpty(request.getCookies())) {
			throw new Exception("User Invalid");
		}
		for (Cookie cookie : request.getCookies()) {
			if (cookie.getName().equals("User-Auth")) {
				userId = registrationService.getUserId(request);
			}
		}
		Optional<User> user = userRepo.findById(userId);
		if (user.isPresent()) {
			return user.get();
		}else {
			return null;
		}
	}

}
