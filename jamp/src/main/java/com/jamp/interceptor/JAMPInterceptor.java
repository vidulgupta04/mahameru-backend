package com.jamp.interceptor;

import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.util.ObjectUtils;
import org.springframework.web.servlet.HandlerInterceptor;

public class JAMPInterceptor implements HandlerInterceptor{
	@Override
	public boolean preHandle(HttpServletRequest request,HttpServletResponse response,Object handler) throws Exception {
//		if(ObjectUtils.isEmpty(request.getCookies())) {
//			//throw new Exception("BAD COOKIE");
//			return false;
//		}
//		for(Cookie cookie : request.getCookies()) {
//			if(cookie.getName().equals("User-Auth")) {
//				return true;
//			}
//		}
		String header = request.getHeader("Authorization");
		if(ObjectUtils.isEmpty(header)) {
			return false;
		}else {
			String auth = header.split("=")[1];
			
		}
		return true;
		//throw new Exception("BAD COOKIE");
	}
	
}