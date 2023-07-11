package com.jamp.utility;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import javax.annotation.PostConstruct;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.jamp.entity.Product;
import com.jamp.repository.ProductDetailsRepository;

@Component
public class CacheUtility {

	@Autowired
	private ProductDetailsRepository productDetailsRepo;
	
	private static Set<String> cropNames = new HashSet<String>();
	
	private static long insideCount = 0;
	
	@PostConstruct
	private void init() {
		updateList();
	}
	
	public static Set<String> getCropNames(){
		return cropNames;
	}
	
	@Scheduled(cron = "0 0/1 * * * ?") 
	private void updateCache() {
		updateList();
	}
	private void updateList() {
		long count = productDetailsRepo.count();
		if(count>insideCount) {
			List<Product> listOfProducts=productDetailsRepo.findAll();
			for(long i=insideCount;i<count;i++) {
				cropNames.add(listOfProducts.get((int)i).getTitle().toLowerCase());
			}
			insideCount=count;
		}
	}
}
