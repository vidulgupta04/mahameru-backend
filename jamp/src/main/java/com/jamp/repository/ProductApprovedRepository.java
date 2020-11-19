package com.jamp.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.jamp.entity.ProductApproved;

public interface ProductApprovedRepository extends MongoRepository<ProductApproved, String> {

}
