package com.jamp.app;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.web.servlet.config.annotation.DefaultServletHandlerConfigurer;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import org.springframework.web.servlet.view.InternalResourceViewResolver;

import com.jamp.interceptor.JAMPInterceptor;

@Configuration
@EnableWebMvc
@Order(Ordered.LOWEST_PRECEDENCE)
public class JAMPMVCConfig implements WebMvcConfigurer {
	@Autowired
	JAMPInterceptor interceptor;
	
	@Bean
	public InternalResourceViewResolver viewResolver() {
		InternalResourceViewResolver resolver = new InternalResourceViewResolver();
		resolver.setPrefix("WEB-INF/views/");
		resolver.setSuffix(".html");
		return resolver;
	}
	@Override
	public void configureDefaultServletHandling(DefaultServletHandlerConfigurer configurer) {
		configurer.enable();
	}
	@Override
	public void addResourceHandlers(final ResourceHandlerRegistry registry) {
		registry.addResourceHandler("/resources/**").addResourceLocations("resources/");
		registry.addResourceHandler("/view/**").addResourceLocations("WEB-INF/views/");
	}
	@Override
	public void addInterceptors(InterceptorRegistry registery) {
		registery.addInterceptor(interceptor)
		.excludePathPatterns("/login")
		.excludePathPatterns("/")
		.excludePathPatterns("/admin")
		.excludePathPatterns("/getProduct")
		.excludePathPatterns("/getFeeds")
		.excludePathPatterns("/addFeeds")
		//.excludePathPatterns("/sendEmail")
		.excludePathPatterns("/soniFVADD")
		.excludePathPatterns("/soniFVGET")
		.excludePathPatterns("/getGuestDetails")
		.excludePathPatterns("/updateGuestDetails")
		.excludePathPatterns("/userAuthVerify")
		.excludePathPatterns("/verifyUserName")
		.excludePathPatterns("/resetPassword")
		.excludePathPatterns("/confirmResetPassword")
		.excludePathPatterns("/register")
		.excludePathPatterns("/privacy")
		.excludePathPatterns("/termCond")
		.excludePathPatterns("/resources/**")
		.excludePathPatterns("/view/**")
		.excludePathPatterns("/favicon.ico");
	}
}
