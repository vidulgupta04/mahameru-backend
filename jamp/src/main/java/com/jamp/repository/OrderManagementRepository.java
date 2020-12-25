package com.jamp.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import com.jamp.entity.Order;

public interface OrderManagementRepository extends MongoRepository<Order, String> {
	public Order findByUserID(String userId);
}
