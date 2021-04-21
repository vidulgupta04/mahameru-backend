package com.jamp.app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;
import org.springframework.data.mongodb.repository.config.EnableMongoRepositories;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;

import com.jamp.interceptor.JAMPInterceptor;

@Configuration
@EnableAutoConfiguration
@SpringBootApplication(scanBasePackages = "com.jamp.*")
@ComponentScan({"com.jamp.*"})
@EnableMongoRepositories(basePackages = "com.jamp.repository")
@EnableScheduling
public class JAMPApplication extends SpringBootServletInitializer{

	public static void main(String[] args) {
		SpringApplication.run(JAMPApplication.class, args);
	}
	
	@Bean
	public JAMPInterceptor jampInterceptor() {
		return new JAMPInterceptor();
	}
}
