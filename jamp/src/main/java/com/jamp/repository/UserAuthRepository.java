package com.jamp.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.jamp.entity.UserAuth;

public interface UserAuthRepository extends MongoRepository<UserAuth, String>{

	public UserAuth findByUserAuthValue(String userAuth);
}
